import marvin.image.MarvinImage;
import marvin.io.MarvinImageIO;

public class Main {
    public static void main(String[] args) {

        MarvinImage image = MarvinImageIO.loadImage("ascii-pineapple.jpg");
        int height = image.getHeight();
        int width = image.getWidth();

        String allAsciiOptions = "`^\",:;Il!i~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$";
        char[][] ascii = new char[height][width];

        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {

                int r = image.getIntComponent0(y,x);
                int g = image.getIntComponent1(y,x);
                int b = image.getIntComponent2(y,x);

                int brightness = (r + g + b) / 3;
                int index = (int) Math.round(brightness * (allAsciiOptions.length() - 1) / 255.0);
                ascii[x][y] = allAsciiOptions.charAt(index);
            }
        }

        for (int x = 0; x < height; x++) {
            for (int y = 0; y < width; y++) {
                System.out.print(ascii[x][y]);
            }
            System.out.println();
        }
    }
}