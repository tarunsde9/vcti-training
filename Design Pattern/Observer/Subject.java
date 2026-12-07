package Observer;

import java.util.ArrayList;

import java.util.List;

public interface Subject {
    void register(Observer unit);
    void deRegister(Observer unit);
    void notification();
}
