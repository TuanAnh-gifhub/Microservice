package mss301.edu.vn.services;

import mss301.edu.vn.pojos.Orchid;
import mss301.edu.vn.repositories.OrchidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrchidServiceImpl implements OrchidService {
    @Autowired
    private OrchidRepository iOrchidRepository;

    @Override
    public List<Orchid> getAllOrchids() {
        return iOrchidRepository.findAll();
    }

    @Override
    public Orchid insertOrchid(Orchid orchid) {
        return iOrchidRepository.save(orchid);
    }

    @Override
    public Orchid updateOrchid(int orchiD, Orchid norchid) {
       Orchid orchid = iOrchidRepository.getById(orchiD);
       if(orchid !=null){
           orchid.setOrchidName(norchid.getOrchidName());
           orchid.setNatural(norchid.isNatural());
           return iOrchidRepository.save(orchid);
       }
       return orchid;
    }

    @Override
    public void deleteOrchid(int orchiD) {
        iOrchidRepository.deleteById(orchiD);
    }

    @Override
    public Optional<Orchid> getOrchidById(int orchiD) {
        return iOrchidRepository.findById(orchiD);
    }

    @Override
    public void test() {

    }

}
