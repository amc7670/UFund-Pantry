import {Component, Input} from '@angular/core';
import {Need} from "../need";

import { NeedService } from '../need.service';

@Component({
  selector: 'app-need-info',
  templateUrl: './need-info.component.html',
  styleUrl: './need-info.component.css'
})
export class NeedInfoComponent {
  @Input() need? : Need;

  constructor(private needService: NeedService) {}

  /**
   * Saves the need when it gets updated
   */
  save(): void {
    if (this.need) {
      this.needService.updateNeed(this.need).subscribe();
    }
  }
}
