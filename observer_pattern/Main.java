package observer_pattern;

import observer_pattern.notifiers.EmailNotifier;
import observer_pattern.notifiers.FacebookNotifier;
import observer_pattern.notifiers.PhoneNotifier;
import observer_pattern.notifiers.YoutubeNotifier;

public class Main {
  public static void main(String[] args) throws Exception {
    VideoData videoData = new VideoData();

    new EmailNotifier(videoData);
    new PhoneNotifier(videoData);
    YoutubeNotifier youtubeNotifier = new YoutubeNotifier(videoData);

    videoData.setTitle("Observer Design Pattern");

    videoData.detachObserver(youtubeNotifier);
    System.out.println("-------------------------------");

    videoData.setDescription("Ongdev's video");

    new FacebookNotifier(videoData);
    System.out.println("-------------------------------");

    videoData.setFileName("A very good tutorial");

  }
}