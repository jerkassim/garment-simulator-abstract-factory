public class Main {

    interface Top {
        String getDescription();
    }

    interface Pants {
        String getDescription();
    }

    interface Shoes {
        String getDescription();
    }

    interface GarmentFactory {
        Top createTop();
        Pants createPants();
        Shoes createShoes();
    }

    static class ProfessionalTop implements Top {
        public String getDescription() {
            return "Professional Top: Button-down shirt";
        }
    }

    static class ProfessionalPants implements Pants {
        public String getDescription() {
            return "Professional Pants: Dress slacks";
        }
    }

    static class ProfessionalShoes implements Shoes {
        public String getDescription() {
            return "Professional Shoes: Leather dress shoes";
        }
    }

    static class CasualTop implements Top {
        public String getDescription() {
            return "Casual Top: T-shirt";
        }
    }

    static class CasualPants implements Pants {
        public String getDescription() {
            return "Casual Pants: Jeans";
        }
    }

    static class CasualShoes implements Shoes {
        public String getDescription() {
            return "Casual Shoes: Sneakers";
        }
    }

    static class PartyTop implements Top {
        public String getDescription() {
            return "Party Top: Sequined blouse";
        }
    }

    static class PartyPants implements Pants {
        public String getDescription() {
            return "Party Pants: Stylish fitted pants";
        }
    }

    static class PartyShoes implements Shoes {
        public String getDescription() {
            return "Party Shoes: High-gloss party shoes";
        }
    }

    static class ProfessionalGarmentFactory implements GarmentFactory {
        public Top createTop() {
            return new ProfessionalTop();
        }

        public Pants createPants() {
            return new ProfessionalPants();
        }

        public Shoes createShoes() {
            return new ProfessionalShoes();
        }
    }

    static class CasualGarmentFactory implements GarmentFactory {
        public Top createTop() {
            return new CasualTop();
        }

        public Pants createPants() {
            return new CasualPants();
        }

        public Shoes createShoes() {
            return new CasualShoes();
        }
    }

    static class PartyGarmentFactory implements GarmentFactory {
        public Top createTop() {
            return new PartyTop();
        }

        public Pants createPants() {
            return new PartyPants();
        }

        public Shoes createShoes() {
            return new PartyShoes();
        }
    }

    static class GarmentSet {
        private final Top top;
        private final Pants pants;
        private final Shoes shoes;

        public GarmentSet(GarmentFactory factory) {
            this.top = factory.createTop();
            this.pants = factory.createPants();
            this.shoes = factory.createShoes();
        }

        public void showOutfit() {
            System.out.println(top.getDescription());
            System.out.println(pants.getDescription());
            System.out.println(shoes.getDescription());
        }
    }

    public static void main(String[] args) {
        System.out.println("Garment Simulator Using Abstract Factory\n");

        System.out.println("Professional Outfit:");
        new GarmentSet(new ProfessionalGarmentFactory()).showOutfit();

        System.out.println("\nCasual Outfit:");
        new GarmentSet(new CasualGarmentFactory()).showOutfit();

        System.out.println("\nParty Outfit:");
        new GarmentSet(new PartyGarmentFactory()).showOutfit();
    }
}

