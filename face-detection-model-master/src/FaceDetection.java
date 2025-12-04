import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;

public class FaceDetection {
    public static void main(String[] args) {

        // Step 1: Load the OpenCV library
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        // Step 2: Load the pre-trained face detection model
        CascadeClassifier faceDetector =
            new CascadeClassifier("resources/haarcascade_frontalface_default.xml");

        // Step 3: Load the test image
        Mat image = Imgcodecs.imread("resources/image3.jpg");

        if (image.empty()) {
            System.out.println("Could not load image. Check the path!");
            return;
        }

        // Step 4: Detect faces in the image
        MatOfRect faceDetections = new MatOfRect();
        faceDetector.detectMultiScale(image, faceDetections);

        // Step 5: Print number of faces detected
        System.out.println("Faces detected: " + faceDetections.toArray().length);
    }
}
