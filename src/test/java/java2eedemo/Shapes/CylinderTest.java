package java2eedemo.Shapes;

//import org.example.shared.Helpers;
/*
class CylinderTest {
    private Cylinder cy1;
    private Cylinder cy2;
    private Cylinder cy3;
    private Circle cr1;
    private Circle cr2;


    @BeforeEach
    void setUp() {
        cr1 = new Circle();
        cr2 = new Circle(10);
        cy1 = new Cylinder();
        cy2 = new Cylinder(cr1, 10);
        cy3 = new Cylinder(cr2, 10);
    }

    @Test
    void getBase() {
        assertEquals(cr1, cy2.getBase());
        assertEquals(cr2, cy3.getBase());
    }

    @Test
    void setBase() {
        cr1.setRadius(15);
        cy1.setBase(cr1);
        assertEquals(cr1, cy1.getBase());
        cr2.setRadius(15);
        cy2.setBase(cr2);
        assertEquals(cr2, cy2.getBase());
    }

    @Test
    void getHeight() {
        assertEquals(0, cy1.getHeight());
        assertEquals(10, cy2.getHeight());
        assertEquals(10, cy3.getHeight());
    }

    @Test
    void setHeight() {
        cy1.setHeight(15);
        assertEquals(15, cy1.getHeight());
        cy2.setHeight(20);
        assertEquals(20, cy2.getHeight());
        cy3.setHeight(25);
        assertEquals(25, cy3.getHeight());
        ;
    }

    @Test
    void getVolume() {
        cr1.setRadius(10);
        cy1.setBase(cr1);
        cy1.setHeight(15);
        assertEquals("4712.4", Helpers.round(cy1.getVolume(),1));
        cr2.setRadius(20);
        cy2.setBase(cr2);
        cy2.setHeight(25);
        assertEquals("31415.9", Helpers.round(cy2.getVolume(),1));
        cr2.setRadius(30);
        cy3.setBase(cr2);
        cy3.setHeight(35);
        assertEquals("98960.2", Helpers.round(cy3.getVolume(),1));

    }

    @Test
    void toStringVolume() {
        // &times;
        // &pi;
        // &sup2;
        // &cong;
        cr1.setRadius(10);
        cy1.setBase(cr1);
        cy1.setHeight(15);
        assertEquals("15.0 &times; &pi; &times; 10.0&sup2; &cong; 4712.4", cy1.toStringVolume());
        cr2.setRadius(20);
        cy2.setBase(cr2);
        cy2.setHeight(25);
        assertEquals("25.0 &times; &pi; &times; 20.0&sup2; &cong; 31415.9", cy2.toStringVolume());
        cr2.setRadius(30);
        cy3.setBase(cr2);
        cy3.setHeight(35);
        assertEquals("35.0 &times; &pi; &times; 30.0&sup2; &cong; 98960.2", cy3.toStringVolume());
    }

    @Test
    void getSurfaceArea() {
        cr1.setRadius(10);
        cy1.setBase(cr1);
        cy1.setHeight(15);
        assertEquals("1570.8", Helpers.round(cy1.getSurfaceArea(),1));
        cr2.setRadius(20);
        cy2.setBase(cr2);
        cy2.setHeight(25);
        assertEquals("5654.9", Helpers.round(cy2.getSurfaceArea(),1));
        cr2.setRadius(30);
        cy3.setBase(cr2);
        cy3.setHeight(35);
        assertEquals("12252.2", Helpers.round(cy3.getSurfaceArea(),1));
    }

    @Test
    void toStringSurfaceArea() {
        // &times;
        // &pi;
        // &sup2;
        // &cong;
        cr1.setRadius(10);
        cy1.setBase(cr1);
        cy1.setHeight(15);
        assertEquals("2(&pi;&times;10&times;15) + 2(&pi;&times;10&sup2;) &cong; 1570.8", cy1.toStringSurfaceArea());
        cr2.setRadius(20);
        cy2.setBase(cr2);
        cy2.setHeight(25);
        assertEquals("2(&pi;&times;20&times;25) + 2(&pi;&times;20&sup2;) &cong; 5654.9", cy2.toStringSurfaceArea());
        cr2.setRadius(30);
        cy3.setBase(cr2);
        cy3.setHeight(35);
        assertEquals("2(&pi;&times;30&times;35) + 2(&pi;&times;30&sup2;) &cong; 12252.2", cy3.toStringSurfaceArea());
    }
}*/