

// This is a dummy Controller, so the View compiles
public class Controller {
    private View view;
    private EncryptionEngine encryptionEngine;

    public Controller() {
        this.view = new View(this);
        this.encryptionEngine = new EncryptionEngine(this);
    }

    public void encryptButtonClicked(){

        view.setOutputText("");
        view.getEncryptionKey();

        
        view.setOutputText(encryptionEngine.encrypt(view.getInputText()));
    }

    public void decryptButtonClicked(){

        view.setOutputText("");
        view.getEncryptionKey();


        view.setOutputText(encryptionEngine.decrypt(view.getInputText()));
    }

}
