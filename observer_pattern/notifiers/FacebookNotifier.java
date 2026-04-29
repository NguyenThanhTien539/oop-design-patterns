package observer_pattern.notifiers;

import observer_pattern.base.Observer;
import observer_pattern.base.Subject;
import observer_pattern.VideoData;

public class FacebookNotifier extends Observer {
  public FacebookNotifier(Subject subject) {
    this.subject = subject;
    this.subject.attachObserver(this);
  }

  @Override
  public void notify(Object arg) {
    if (this.subject instanceof VideoData videoData) {
      System.out.printf(
          "Notify all subscribers via FACEBOOK with new data" +
              "\n\tName: %s" +
              "\n\tDescription: %s" +
              "\n\tFile name: %s%n",
          videoData.getTitle(),
          videoData.getDescription(),
          videoData.getFileName());
    }
  }

}
