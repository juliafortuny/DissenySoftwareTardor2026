public interface SubjectBPM {
    void registerObserver(ObserverBPM o);
    void removeObserver(ObserverBPM o);
    void notifyObservers();
}
