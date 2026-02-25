
package finalproject.bank;

public class MultimediaContent {
      private String title;
    private String type;

    public MultimediaContent(String title, String type) {
        this.title = title;
        this.type = type;
    }

    public void play() {
        System.out.println("Playing content>> " + title);
    }
}
