public class LocationData {
    public String gridID;
    public int gridX;
    public int gridY;
    public String city;
    public String state;

    LocationData(String gridID, int gridX, int gridY, String city, String state) {
        this.gridID = gridID;
        this.gridX = gridX;
        this.gridY = gridY;
        this.city = city;
        this.state = state;
    }

    @Override
    public String toString() {
        return "Grid ID: " + gridID + "\nGridX: " + gridX + "\nGridY: " + gridY + "\nCity: " + city + "\nState: " + state;
    }
}
