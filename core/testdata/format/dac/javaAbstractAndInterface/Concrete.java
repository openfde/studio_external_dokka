public class Concrete extends Abstract implements Interface {
    /**
     * make concrete
     * @param representation a description of the concrete
     */
    public Concrete(String representation) {
        internalRepresentation = representation;
    }
    /**
     * @return concrete Abstract created by this factory
     */
    public Abstract aFacory { return Concrete("factory-made") }

    /**
     * @return the other face of this Concrete inter-face
     */
    public Interface otherFace() { return Concrete(new StringBuilder(internalRepresentation).reverse().toString()) }

    @override public String descriptor() { return "Concrete " + internalRepresentation; }

}