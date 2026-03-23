public class App {
    public static void main(String[] args) throws Exception {
        Grid board = new Grid(3, 3);
        board.populate(5);
        board.printGrid();
    }
}
