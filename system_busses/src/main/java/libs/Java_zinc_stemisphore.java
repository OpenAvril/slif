package libs;
import com.sun.jna.Library;
import com.sun.jna.Native;
public interface Java_zinc_stemisphore extends Library {
    Java_zinc_stemisphore INSTANCE = (Java_zinc_stemisphore) Native.load("libzinc_stemisphore.a", Java_zinc_stemisphore.class);
    boolean get_FLAG_isNewDataReadyForInput(byte sysThreadId, byte handle_Id, byte[] busId);
    boolean get_FLAG_isNewDataReadyForOutput(byte sysThreadId, byte handle_Id, byte[] busId);
    byte generateHandle(byte sysThreadId);
    void generateProgram(byte sysThreadId);
    void load(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId, byte[] byte_Data);
    void reInitialiseHandle(byte sysThreadId, byte handle_Id, byte[] MAX_NUMBER_OF_JUNCTIONS);
    byte[] unload(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId);
    void terminateProgram(byte sysThreadId);
}