package observer_pattern;

import observer_pattern.base.Subject;

public class VideoData extends Subject {
  private String title;
  private String description;
  private String fileName;

  public VideoData(String title, String description, String fileName) {
    this.title = title;
    this.description = description;
    this.fileName = fileName;
  }

  public VideoData() {
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public String getFileName() {
    return fileName;
  }

  public void setTitle(String title) {
    this.title = title;
    videoDataChanged();
  }

  public void setDescription(String description) {
    this.description = description;
    videoDataChanged();
  }

  public void setFileName(String fileName) {
    this.fileName = fileName;
    videoDataChanged();
  }

  private void videoDataChanged() {
    notifyObservers(null);
  }

}
