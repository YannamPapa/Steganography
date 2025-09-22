import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class ImageSteganography {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String imagePath = "C:/Users/Y.PAPA/OneDrive/Pictures/WhatsApp Image 2025-06-12 at 12.32.14_cfea59b9.jpg";

        File imgFile = new File(imagePath);
        if (!imgFile.exists()) {
            System.out.println("Error: Image file does not exist!");
            return;
        }

        BufferedImage img = null;
        try {
            img = ImageIO.read(imgFile);
        } catch (IOException e) {
            System.out.println("Error: Failed to load the image. Check the file format and path.");
            return;
        }

        System.out.print("Enter secret message: ");
        String msg = sc.nextLine();

        System.out.print("Enter a passcode: ");
        String password = sc.nextLine();

        HashMap<Character, Integer> d = new HashMap<>();
        HashMap<Integer, Character> c = new HashMap<>();

        for (int i = 0; i < 255; i++) {
            d.put((char) i, i);
            c.put(i, (char) i);
        }

        int m = 0, n = 0, z = 0;

        for (int i = 0; i < msg.length(); i++) {
            if (n >= img.getHeight() || m >= img.getWidth()) {
                System.out.println("Error: Message too long for the image!");
                return;
            }

            int rgb = img.getRGB(m, n);
            int red = (rgb >> 16) & 0xFF;
            int green = (rgb >> 8) & 0xFF;
            int blue = rgb & 0xFF;

            if (z == 0) red = d.get(msg.charAt(i));
            else if (z == 1) green = d.get(msg.charAt(i));
            else blue = d.get(msg.charAt(i));

            int newRgb = (red << 16) | (green << 8) | blue;
            img.setRGB(m, n, newRgb);

            n++;
            m++;
            z = (z + 1) % 3;
        }

        try {
            ImageIO.write(img, "jpg", new File("encryptedImage.jpg"));
            System.out.println("Message hidden successfully in encryptedImage.jpg!");
        } catch (IOException e) {
            System.out.println("Error: Could not save encrypted image!");
            return;
        }

        StringBuilder message = new StringBuilder();
        n = 0;
        m = 0;
        z = 0;

        System.out.print("Enter passcode for Decryption: ");
        String pas = sc.nextLine();

        if (password.equals(pas)) {
            for (int i = 0; i < msg.length(); i++) {
                if (n >= img.getHeight() || m >= img.getWidth()) break;

                int rgb = img.getRGB(m, n);
                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;

                char ch;
                if (z == 0) ch = c.get(red);
                else if (z == 1) ch = c.get(green);
                else ch = c.get(blue);

                message.append(ch);

                n++;
                m++;
                z = (z + 1) % 3;
            }
            System.out.println("Decryption message: " + message);
        } else {
            System.out.println("YOU ARE NOT AUTHORIZED!");
        }
    }
}