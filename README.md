# ![Java](https://img.shields.io/badge/Java-Core-orange) Image Steganography

[![License](https://img.shields.io/badge/License-MIT-blue)](https://opensource.org/licenses/MIT)

## Project Overview
This **Image Steganography** project hides secret messages or text inside images using **Core Java**. It ensures **data confidentiality** and protects sensitive information by embedding it within image pixels, making it invisible to the naked eye.

---

## Features
- Hide secret text messages inside an image.  
- Retrieve hidden messages using a **passcode**.  
- Prevents unauthorized access to sensitive data.  
- Checks message length against image size to prevent errors.  
- Fully **console-based**, simple, and easy to use.  

---

## Technologies Used
- **Programming Language:** Java (Core Java)  
- **Libraries:**  
  - `javax.imageio.ImageIO`  
  - `java.awt.image.BufferedImage`  
  - `java.util.Scanner`  
  - `java.util.HashMap`  
- **Concepts:**  
  - Object-Oriented Programming (OOP)  
  - Collections (`HashMap`)  
  - Exception Handling (`IOException`, `InputMismatchException`)  
  - File Handling and Image Processing  

---

## How It Works
1. User provides an **image**, a **secret message**, and a **passcode**.  
2. Each character in the message is converted to ASCII and stored in the **RGB values** of the image pixels.  
3. Modified image is saved as `encryptedImage.jpg`.  
4. To decrypt, user inputs the correct **passcode**, and the program retrieves the hidden message.

---

## Installation & Usage
1. Clone or download the repository.  
2. Place your input image in a known directory (e.g., `C:/Users/.../Pictures`).  
3. Update the **image path** in `ImageSteganography.java`.  
4. Compile the program:  
```bash
## compile the program
javac ImageSteganography.java
## Run the program:
java ImageSteganography

Follow console instructions to hide or retrieve messages.
