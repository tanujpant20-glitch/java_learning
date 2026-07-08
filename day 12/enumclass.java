public class enumclass {
    public static void main(String[] args) {
        Direction d1=Direction.NORTH;
        d1.move();
    }
}

enum Direction{
    NORTH(0){
        @Override
        void move(){
            System.out.println("moved toward North direction");
        }
    },
    SOUTH(0){
        @Override
        void move(){
            System.out.println("moved toward South direction");
        }
    },
    WEST(0){
        @Override
        void move(){
            System.out.println("moved toward West direction");
        }
    },
    EAST(0){
        @Override
        void move(){
            System.out.println("moved toward East direction");
        }
    };

    private int degree;
    Direction(int degree){
        this.degree=degree;
    }
    abstract void move();
}