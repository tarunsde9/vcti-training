class ThrowException extends Exception {
    public static void throwException() throws CustomException {
        throw new CustomException("This is checked exception");
    }
}
