public class Abstract {
    protected String internalRepresentation
    /**
     * make sure concrete is Abstract
     */
    public Abstract() { }

    /**
     * @return concrete Abstract created by this factory
     */
    public abstract Abstract aFacory { }

    /**
     * @return a descriptor of this concrete object
     */
    public String descriptor() { return "Abstract"; }
}