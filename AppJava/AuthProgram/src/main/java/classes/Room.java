package classes;

public class Room {
    private Integer id;
    private String number;
    private double area;
    private int guests;
    private byte[] photo; // can be null

    public Room() {}

    public Room(Integer id, String number, double area, int guests, byte[] photo) {
        this.id = id;
        this.number = number;
        this.area = area;
        this.guests = guests;
        this.photo = photo;
    }

    public Room(String number, double area, int guests, byte[] photo) {
        this(null, number, area, guests, photo);
    }

    public Integer getId() { return id; }
    public String getNumber() { return number; }
    public double getArea() { return area; }
    public int getGuests() { return guests; }
    public byte[] getPhoto() { return photo; }

    public void setId(Integer id) { this.id = id; }
    public void setNumber(String number) { this.number = number; }
    public void setArea(double area) { this.area = area; }
    public void setGuests(int guests) { this.guests = guests; }
    public void setPhoto(byte[] photo) { this.photo = photo; }
}

