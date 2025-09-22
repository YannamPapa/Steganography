Image Steganography

Project Overview

This Image Steganography project hides secret messages or text inside images using Core Java. It ensures data confidentiality and protects sensitive information by embedding it within image pixels, making it invisible to the naked eye.

Features

Hide secret text messages inside an image.

Retrieve hidden messages using a passcode.

Prevents unauthorized access to sensitive data.

Checks message length against image size to prevent errors.

Fully console-based, simple, and easy to use.

Technologies Used

Programming Language: Java (Core Java)

Libraries:

javax.imageio.ImageIO

java.awt.image.BufferedImage

java.util.Scanner

java.util.HashMap

Concepts:

Object-Oriented Programming (OOP)

Collections (HashMap)

Exception Handling (IOException, InputMismatchException)

File Handling and Image Processing

How It Works

User provides an image, a secret message, and a passcode.

Each character in the message is converted to ASCII and stored in the RGB values of the image pixels.

Modified image is saved as encryptedImage.jpg.

To decrypt, user inputs the correct passcode, and the program retrieves the hidden message.

Installation & Usage

Clone or download the repository.

Place your input image in a known directory (e.g., C:/Users/.../Pictures).

Update the image path in ImageSteganography.java.

Compile the program:

javac ImageSteganography.java


Run the program:

java ImageSteganography


Follow console instructions to hide or retrieve messages.

Future Enhancements

Add a GUI using Swing or JavaFX.

Encrypt messages before hiding for extra security.

Support multiple image formats (PNG, BMP, JPG).

Auto-adjust image size based on message length.

Batch process multiple messages/images.

Project Goal

To provide a secure, simple, and efficient method for hiding sensitive information in images using Core Java, while keeping it easy to use and extend in the future.

Author

Yannam Papa – Developed as part of learning projects in Core Java and data security techniques.
