package main;

public class Validator {

    private final Controller controller;

    public Validator(Controller controller) {
        this.controller = controller;
    }

    public boolean validateEncryptionKey(String encryptionKey){
        return encryptionKey.matches("^[0-9]+$");
    }

    public boolean validateInputText(String inputText){
        return inputText.matches("^[A-Z ]+$");
    }

}
