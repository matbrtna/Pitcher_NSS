//package cz.cvut.fel.nss.sem.filters;
//
//import cz.cvut.fel.nss.sem.entities.reservation.Reservation;
//import cz.cvut.fel.nss.sem.entities.users.Player;
//import cz.cvut.fel.nss.sem.entities.reservation.*;
//
//public class UserValidationFilter implements Filter<Reservation> {
//
//    @Override
//    public Reservation filter(Reservation reservation) {
//        Player player = reservation.getReservatingPlayer();
//        if(!player.isLogged()) { //TODO udelat funkci
//            return null;         //todo udelat tady aby mu vyskocilo ze neni logged na jeho aktivnim oknu
//        }
//        return reservation;
//    }
//}
