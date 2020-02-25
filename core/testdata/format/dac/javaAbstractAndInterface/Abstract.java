public class Abstract {
    protected String internalRepresentation;
    public String name = "TotallyArt"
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

    /**
     * Everything abstract is art somehow
     */
    public boolean isThisArt { return true; }
}