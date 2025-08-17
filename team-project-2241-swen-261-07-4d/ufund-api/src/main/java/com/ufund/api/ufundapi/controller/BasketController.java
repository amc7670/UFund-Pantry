package com.ufund.api.ufundapi.controller;

import com.ufund.api.ufundapi.model.AuthService;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.persistence.UserFileDAO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.ServerResponse;

@RestController
@RequestMapping("funding")
public class BasketController {

    private UserFileDAO userFileDAO;
    private CupboardDAO cupboardDAO;
    private AuthService authService;
    private static final Logger LOG = Logger.getLogger(BasketController.class.getName());
    /**
     * Creates a REST API controller to respond to requests
     *
     * @param userFileDAO The {@link UserFileDAO} to perform CRUD operations
     * <br>
     * This dependency is injected by the Spring Framework
     */
    public BasketController(UserFileDAO userFileDAO, CupboardDAO cupboardDAO, AuthService authService){
        this.userFileDAO = userFileDAO;
        this.cupboardDAO = cupboardDAO;
        this.authService = authService;
    }

    /**
     * Get's a user's basket
     * @param session the user's session id
     * @return HttpStatus.ok if the basket is successfully retrieved
     */
    @GetMapping()
    public ResponseEntity<List<Need>> getBasket(HttpSession session){
        final User user = authService.findUser(session.getId());
        final List<Need> basket =
                user.getBasket().stream().map(
                        (Integer needId) -> {
                            try {
                                return cupboardDAO.getNeed(needId);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        }
                ).toList();
        LOG.info("GET /funding");
        return new ResponseEntity<>(basket, HttpStatus.OK);
    }

    /**
     * Gets the previous basket
     * @param session the user's HttpSession
     * @return httpStatus OK if the need is added,
     *         httpStatus NOT_FOUND if the need is not added
          * @throws IOException 
          */
         @GetMapping("/prevBasket")
         public ResponseEntity<List<String>> getPrevBasket(HttpSession session) throws IOException{
        final User user = authService.findUser(session.getId());
        // final List<Need> prevBasket =
        //         user.getPrevBasket().stream().map(
        //                 (Integer needId) -> {
        //                     try {
        //                         return cupboardDAO.getNeed(needId);
        //                     } catch (IOException e) {
        //                         throw new RuntimeException(e);
        //                     }
        //                 }
        //         ).toList();

        final List<String> prevBasket = user.getPrevBasket();

        LOG.info("GET /funding"+"/prevBasket");
        return new ResponseEntity<>(prevBasket, HttpStatus.OK);
    }

    /**
     * Adds a need to the basket
     * @param need the need to be added to the basket
     * @param session the session id
     * @return httpStatus OK if the need is added, and httpStatus NOT_FOUND if the need is not added
     */
    @PutMapping("")
    public ResponseEntity<ServerResponse> addNeedToBasket(@RequestBody Need need, HttpSession session){
        final User user = authService.findUser(session.getId());

        LOG.info("PUT " + user.getUserName() + " " + need.getName());
        try {
            boolean addNeed = user.addNeedToBasket(need.getID());
            if (addNeed) {
                userFileDAO.updateUser(user);
                return new ResponseEntity<>( HttpStatus.OK);
            }
            else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Removes a need from the basket
     * @param id the id of the need to be removed
     * @param session the session id
     * @return status OK if the need is deleted, status NOT_FOUND if the need is not deleted, and status
     * INTERNAL_SERVER_ERROR if there was an error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> remNeedFromBasket(@PathVariable int id, HttpSession session){
        final User user = authService.findUser(session.getId());
        LOG.info("DELETE " + user.getUserName() + " need: " + id);
        try{
            boolean needDeleted = user.removeNeedFromBasket(id);
            if(needDeleted){
                userFileDAO.updateUser(user);
                return new ResponseEntity<>("Success", HttpStatus.OK);
            }
            else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        catch (IOException e){
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Does the checkout function of basket
     * @param session httpsession key
     * @return status OK if the need is deleted, status NOT_FOUND if the need is not deleted, and status
     * INTERNAL_SERVER_ERROR if there was an error
     */
    @DeleteMapping("/checkout")
    public ResponseEntity<String> checkoutFromBasket(HttpSession session){
        final User user = authService.findUser(session.getId());

        LOG.info("DELETE " + user.getUserName());
        try{
            List<Integer> basket = user.getBasket();
            List<String> newPrev = new ArrayList<String>();
            boolean checkedOut = user.checkout();
            if(checkedOut){
                basket.forEach(needID -> {
                    try {
                        if(cupboardDAO.getNeeds()!=null){
                            Need need = cupboardDAO.getNeed(needID);
                            newPrev.add(need.getName());
                        }
                        cupboardDAO.deleteNeed(needID);
                    }catch(IOException e) {}
                });
                user.setPrevBasket(newPrev);
                userFileDAO.updateUser(user);
                return new ResponseEntity<>(HttpStatus.OK);
            }
            else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
        catch (IOException e){
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
