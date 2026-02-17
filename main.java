abstract class Objects {

    abstract void showshape();

    public void shape() {
        System.out.println("I'm from abstract class");
    }
}

class Sphere extends Objects {
    void showshape() {
        System.out.println("I'm a Sphere");
    }
}

class Cuboid extends Objects {
    void showshape() {
        System.out.println("I'm a Cuboid");
    }
}

class Prism extends Objects {
    void showshape() {
        System.out.println("I'm a Prism");
    }
}

class Main { // <-- remove public keyword
    public static void main(String args[]) {

        Objects obj = new Sphere();
        obj.showshape();
        obj.shape();

        obj = new Cuboid();
        obj.showshape();

        obj = new Prism();
        obj.showshape();
        obj.shape();
    }
}
