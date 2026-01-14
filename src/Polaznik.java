public class Polaznik {
    private String ime;
    private String prezime;
    private String email;

    public Polaznik(String ime, String prezime, String email) {
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
    }

    public String ispisPolaznika() {
        return "Ime: " + ime + ", Prezime: " + prezime + ", E-mail: " + email;
    }

    public String getEmail() {
        return email;
    }

}
