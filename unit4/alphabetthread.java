class ForwardThread extends Thread {

    public void run() {

        for (char ch = 'A'; ch <= 'Z'; ch++) {

            System.out.println("Forward Thread : " + ch);

            try {
                Thread.sleep(1000); // 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class ReverseThread extends Thread {

    public void run() {

        for (char ch = 'Z'; ch >= 'A'; ch--) {

            System.out.println("Reverse Thread : " + ch);

            try {
                Thread.sleep(2000); // 2 seconds
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class alphabetthread {

    public static void main(String[] args) {

        ForwardThread t1 = new ForwardThread();
        ReverseThread t2 = new ReverseThread();

        t1.start();

        try {
            t1.join(); // wait until first thread finishes
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        t2.start();

        try {
            t2.join(); // wait until second thread finishes
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Both threads finished execution");
    }
}
