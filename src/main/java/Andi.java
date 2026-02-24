class Andi {
    static String lieferPizza() throws NichtLieferbarException{
        System.out.println("Andi: Ich fahre zu Bella");
        String pizza;

        try {
            pizza = Bella.machPizza();
        }
        catch (OfenKaputtException e) {
            NichtLieferbarException nichtLieferbarException = new NichtLieferbarException("Essen ist nicht lieferbar!", e);
            throw nichtLieferbarException;
        }

        System.out.println("Andi: Liefere fertige Pizza aus");
        return pizza;
    }
}
