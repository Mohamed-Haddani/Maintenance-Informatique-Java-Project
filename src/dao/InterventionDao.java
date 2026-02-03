package dao;

import java.util.List;
import java.util.Map;
import model.Intervention;

public interface InterventionDao extends CrudDao<Intervention> {

    List<Intervention> findByMachine(int machineId);
    List<Intervention> findByTechnicien(int technicienId);

    // statistiques
    Map<String, Integer> countByMonth();
    List<Object[]> pannesFrequentes();
}
