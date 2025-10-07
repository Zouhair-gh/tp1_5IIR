package ma.testingworkshop._5iir1stp.metier;

import ma.testingworkshop._5iir1stp.dao.IDao;

public class MetierImpl implements IMetier{

    private IDao dao;

    public void setDao(IDao dao) {
        this.dao = dao;
    }
    @Override
    public double calcul() {
        return 0;
    }
}
