package usermanager;

import java.time.LocalDateTime;

public abstract class User extends UserManager
{
    private String name;
    private String pass;
    private String email;
    private final LocalDateTime creationDate;
    private LocalDateTime lastModificationDate;
    private final Role role;
    private final int id;

    public User(String name, String pass, String email, Role role)
    {
        this.name = name;
        this.pass = pass;
        this.email = email;
        this.role = role;
        this.creationDate = LocalDateTime.now();
        this.lastModificationDate = LocalDateTime.now();
        id = new_id++; // Will always increment, independent of if users are removed
    }

    //get
    public String getName() {return this.name;};
    public String getEmail() {return this.email;};
    public LocalDateTime getCreationDate() {return this.creationDate;};
    public LocalDateTime getLastModificationDate() {return this.lastModificationDate;};
    public Role getRole() {return this.role;};
    public int getId() {return this.id;}

    //set
    private void modify(Runnable run)
    {
        this.lastModificationDate = LocalDateTime.now();
        run.run();
    }

    protected void changeName(String n) {modify(() -> this.name = n);}
    protected void changePass(String n) {modify(() -> this.pass = n);}
    protected void changeEmail(String n) {modify(() -> this.email = n);}
    

    //methods
    protected boolean passMatch(String pass) {return (this.pass).equals(pass);};

    public void disconnect()
    {
        // to implement in AndroidStudio
    }


}