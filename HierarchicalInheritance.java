import java.util.Scanner;
class RBIBank {
    int rateOfInterest() {
        return 0;
    }
}
class SBIBank extends RBIBank {
    @Override
    int rateOfInterest() {
        return 7;
    }
}
class CBIBank extends RBIBank {
    @Override
    int rateOfInterest() {
        return 8;
    }
}
class ICICIBank extends RBIBank {
    @Override
    int rateOfInterest() {
        return 9;
    }
}
public class HierarchicalInheritance {
    public static void main(String[] args) {
        SBIBank sbi = new SBIBank();
        CBIBank cbi = new CBIBank();
        ICICIBank icici = new ICICIBank();

        System.out.println("SBI Rate of Interest: " + sbi.rateOfInterest() + "%");
        System.out.println("CBI Rate of Interest: " + cbi.rateOfInterest() + "%");
        System.out.println("ICICI Rate of Interest: " + icici.rateOfInterest() + "%");
    }
}