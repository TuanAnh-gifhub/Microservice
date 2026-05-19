package mss301.edu.vn.services;

import mss301.edu.vn.pojos.Orchid;

import java.util.List;
import java.util.Optional;

public interface OrchidService {
    public List<Orchid> getAllOrchids();

    public Orchid insertOrchid(Orchid orchid);

    public Orchid updateOrchid(int orchiD, Orchid orchid);

    public void deleteOrchid(int orchiD);

    public Optional<Orchid> getOrchidById(int orchiD);

    public void test();
}
