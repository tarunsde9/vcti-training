class CustomException1 extends Exception {
    public CustomException1(String message, Exception originalCause) {
        super(message, originalCause);
    }
}
