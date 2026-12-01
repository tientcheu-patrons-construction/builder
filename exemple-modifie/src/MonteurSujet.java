public abstract class MonteurSujet {
    protected SujetExamen sujet = new SujetExamen();

    public abstract void construireEntete();
    public abstract void construireConsignes();
    public abstract void construireExercices();
    public abstract void construireBareme();

    public SujetExamen getSujet() {
        construireEntete();
        construireConsignes();
        construireExercices();
        construireBareme();
        
        return this.sujet;
    }
}
