package main;

import java.util.Objects;


public class Controller {
    private final View view;
    private final EncryptionEngine encryptionEngine;
    private final Validator validator;

    public Controller() {
        this.view = new View(this);
        this.encryptionEngine = new EncryptionEngine(this);
        this.validator = new Validator(this);
    }

    public void buttonClicked(String buttonText) {
        String encryptionKey = view.getEncryptionKey();
        String inputText = view.getInputText();

        if(validator.validateEncryptionKey(encryptionKey)) {
            encryptionEngine.setEncryptionKey(Integer.parseInt(encryptionKey));
            if (validator.validateInputText(inputText)) {
                view.setOutputText(Objects.equals(buttonText, "encrypt")
                        ? encryptionEngine.encrypt(inputText)
                        : encryptionEngine.decrypt(inputText));
            } else {
                view.errorMessage("Invalid input");
            }
        } else {
            view.errorMessage("Invalid encryption key");
        }
    }

}
