package independent;

public class BusTicket {
    private static byte reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId;
    private static long reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId;
    private static short reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId;
    private static byte reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId;
    private static long reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId;
    public BusTicket(byte sysThreadId, short busIdForRoute, byte departureAccessId, long departureJunctionId, long arrivalJunctionId, byte arrivalAccessId) {
        stat_CLASS_boot0_DECLARE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(sysThreadId);
        stat_CLASS_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(sysThreadId);
        stat_CLASS_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(sysThreadId);
        stat_REG_boot0_DECLARE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(sysThreadId);
        stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(sysThreadId);
        stat_REG_boot2_SUBSTANTIATE_OpenEpiCentre_STRUCT_Input(sysThreadId);
        stat_REG_boot3_INITIALISE_OpenEpiCentre_STRUCT_Input(sysThreadId);
        this.set_Departure_AccessId(sysThreadId, departureAccessId);
        this.set_Departure_JunctionId(sysThreadId, departureJunctionId);
        this.set_Arrival_JunctionId(sysThreadId, arrivalJunctionId);
        this.set_Arrival_AccessId(sysThreadId, arrivalAccessId);
    }
    public byte get_Arrival_AccessId(byte sysThreadId) {
        return stat_get_Arrival_AccessId(sysThreadId);
    }
    public long get_Arrival_JunctionId(byte sysThreadId) {
        return stat_get_Arrival_JunctionId(sysThreadId);
    }
    public short get_BusIdForJunctionPair(byte sysThreadId) {
        return stat_get_busId(sysThreadId);
    }
    public byte get_Departure_AccessId(byte sysThreadId) {
        return get_Departure_AccessId(sysThreadId);
    }
    public long get_Departure_JunctionId(byte sysThreadId) {
        return stat_get_Departure_JunctionId(sysThreadId);
    }
    public void set_Arrival_AccessId(byte sysThreadId, byte newValue_arrivalAccessId) {
        stat_set_Arrival_AccessId(sysThreadId, newValue_arrivalAccessId);
    }
    public void set_Arrival_JunctionId(byte sysThreadId, long newValue_arrivalJunctionId) {
        stat_set_Arrival_JunctionId(sysThreadId, newValue_arrivalJunctionId);
    }
    public void set_BusIdForJunctionPair(byte sysThreadId, short value_busId) {
        stat_set_busId(sysThreadId, value_busId);
    }
    public void set_Departure_AccessId(byte sysThreadId, byte newValue_departureAccessId) {
        stat_set_Departure_AccessId(sysThreadId, newValue_departureAccessId);
    }
    public void set_Departure_JunctionId(byte sysThreadId, long newValue_departureJunctionId) {
        stat_set_Departure_JunctionId(sysThreadId, newValue_departureJunctionId);
    }
// private.
    private static void stat_CLASS_boot0_DECLARE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(byte sysThreadId) {

    }
    private  static void stat_CLASS_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(byte sysThreadId) {

    }
    private static void stat_CLASS_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(byte sysThreadId) {

    }
    private static void stat_REG_boot0_DECLARE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(byte sysThreadId) {

    }
    private static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket(byte sysThreadId) {
        stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(sysThreadId);
        stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(sysThreadId);
        stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(sysThreadId);
        stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(sysThreadId);
    }
    private static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(byte sysThreadId) {

    }
    private  static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(byte sysThreadId) {

    }
    private static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId(byte sysThreadId) {

    }
    private static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(byte sysThreadId) {

    }
    private static void stat_REG_boot1_DEFINE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(byte sysThreadId) {

    }
    private static void stat_REG_boot2_SUBSTANTIATE_OpenEpiCentre_STRUCT_Input(byte sysThreadId) {
        stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(sysThreadId);
        stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(sysThreadId);
        stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(sysThreadId);
        stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(sysThreadId);
    }
    private static void stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId = Long.MAX_VALUE;
    }
    private static void stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId = Byte.MAX_VALUE;
    }
    private static void stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId = Short.MAX_VALUE;
    }
    private static void stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId = Long.MAX_VALUE;
    }
    private static void stat_REG_boot2_SUBSTANTIATE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId = Byte.MAX_VALUE;
    }
    private static void stat_REG_boot3_INITIALISE_OpenEpiCentre_STRUCT_Input(byte sysThreadId) {
        stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(sysThreadId);
        stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(sysThreadId);
        stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(sysThreadId);
        stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(sysThreadId);
    }
    private static void stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId = Long.MAX_VALUE;
    }
    private static void stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId = Byte.MAX_VALUE;
    }
    private static void stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId = Short.MAX_VALUE;
    }
    private static void stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId = Long.MAX_VALUE;
    }
    private static void stat_REG_boot3_INITIALISE_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId(byte sysThreadId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId = Byte.MAX_VALUE;
    }
    private static byte stat_get_Arrival_AccessId(byte sysThreadId) {
        return reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId;
    }
    private static long stat_get_Arrival_JunctionId(byte sysThreadId) {
        return reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId;
    }
    private static short stat_get_busId(byte sysThreadId) {
        return reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId;
    }
    private static byte stat_get_Departure_AccessId(byte sysThreadId) {
        return reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId;
    }
    private static long stat_get_Departure_JunctionId(byte sysThreadId) {
        return reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId;
    }
    private static void stat_set_Arrival_AccessId(byte sysThreadId, byte newValue_arrivalAccessId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalAccessId = newValue_arrivalAccessId;
    }
    private static void stat_set_Arrival_JunctionId(byte sysThreadId, long newValue_arrivalJunctionId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_arrivalJunctionId = newValue_arrivalJunctionId;
    }
    private static void stat_set_busId(byte sysThreadId, short value_busId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_busId = value_busId;
    }
    private static void stat_set_Departure_AccessId(byte sysThreadId, byte newValue_departureAccessId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureAccessId = newValue_departureAccessId;
    }
    private static void stat_set_Departure_JunctionId(byte sysThreadId, long newValue_departureJunctionId) {
        reg_ptr_CLIB_Bus_STRUCT_SingleBus_CLASS_StemTicket_departureJunctionId = newValue_departureJunctionId;
    }
}
