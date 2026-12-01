package com.github.openavril.slif.CBOC;

import libs.Java_zinc_stemisphore;

import engine.Global;
import independent.BusTicket;

public class CBOC {
    public static boolean get_FLAG_isNewDataReadyForInput(byte sysThreadId, byte handle_Id, byte[] busId) {
        return true;
    }
    public static boolean get_FLAG_isNewDataReadyForOutput(byte sysThreadId, byte handle_Id, byte[] busId) {
        return true;
    }
    public static byte generateHandle(byte sysThreadId) {
        byte result = Byte.MAX_VALUE;
        try {
            result = Java_zinc_stemisphore.INSTANCE.generateHandle(sysThreadId);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateHandle(byte sysThreadId).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateHandle(byte sysThreadId).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : generateHandle(sysThreadId);.%n");
        }
        return result;
    }
    public static void generateProgram(byte sysThreadId) {
        try {
            Java_zinc_stemisphore.INSTANCE.generateProgram(sysThreadId);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateProgram(byte sysThreadId).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateProgram(byte sysThreadId).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : generateProgram(sysThreadId);.%n");
        }
    }
    public static void load(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId, byte[] byte_Data) {
        try {
            BusTicket ticket = new BusTicket(sysThreadId, Global.stat_CONVERT_ByteArray_To_Int16(sysThreadId, busIdForRoute), departureAccessId, Global.stat_CONVERT_ByteArray_To_Int64(sysThreadId, departureJunctionId), Global.stat_CONVERT_ByteArray_To_Int64(sysThreadId, arrivalJunctionId), arrivalAccessId);
            Java_zinc_stemisphore.INSTANCE.load(
                    sysThreadId,
                    handle_Id,
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int16_To_ByteArray(sysThreadId, ticket.get_BusIdForJunctionPair(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_Byte(sysThreadId, Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Byte_To_ByteArray(sysThreadId, ticket.get_Departure_AccessId(sysThreadId)))),
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int64_To_ByteArray(sysThreadId, ticket.get_Departure_JunctionId(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int64_To_ByteArray(sysThreadId, ticket.get_Arrival_JunctionId(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_Byte(sysThreadId, Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Byte_To_ByteArray(sysThreadId, ticket.get_Arrival_AccessId(sysThreadId)))),
                    byte_Data);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : load(byte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : load(bbyte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : load(byte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo);.%n");
        }
    }
    public static void reInitialiseHandle(byte sysThreadId, byte handle_Id, byte[] MAX_NUMBER_OF_JUNCTIONS) {
        try {
            Java_zinc_stemisphore.INSTANCE.reInitialiseHandle(sysThreadId, handle_Id, MAX_NUMBER_OF_JUNCTIONS);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : reInitialiseHandle(byte sysThreadId, byte handle_Id, byte MAX_NUMBER_OF_JUNCTIONS).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : reInitialiseHandle(byte sysThreadId, byte handle_Id, byte MAX_NUMBER_OF_JUNCTIONS).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : reInitialiseHandle(byte sysThreadId, byte handle_Id, byte MAX_NUMBER_OF_JUNCTIONS);.%n");
        }
    }
    public static byte[] unload(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId) {
        byte[] result = null;
        try {
            BusTicket ticket = new BusTicket(sysThreadId, Global.stat_CONVERT_ByteArray_To_Int16(sysThreadId, busIdForRoute), departureAccessId, Global.stat_CONVERT_ByteArray_To_Int64(sysThreadId, departureJunctionId), Global.stat_CONVERT_ByteArray_To_Int64(sysThreadId, arrivalJunctionId), arrivalAccessId);
            result = Java_zinc_stemisphore.INSTANCE.unload(
                    sysThreadId,
                    handle_Id,
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int16_To_ByteArray(sysThreadId, ticket.get_BusIdForJunctionPair(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_Byte(sysThreadId, Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Byte_To_ByteArray(sysThreadId, ticket.get_Departure_AccessId(sysThreadId)))),
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int64_To_ByteArray(sysThreadId, ticket.get_Departure_JunctionId(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Int64_To_ByteArray(sysThreadId, ticket.get_Arrival_JunctionId(sysThreadId))),
                    Global.stat_CONVERT_ByteArray_To_Byte(sysThreadId, Global.stat_CONVERT_ByteArray_To_ReverseByteArray(sysThreadId, Global.stat_CONVERT_Byte_To_ByteArray(sysThreadId, ticket.get_Arrival_AccessId(sysThreadId)))));
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] busIdForRoute, byte departureAccessId, byte[] departureJunctionId, byte[] arrivalJunctionId, byte arrivalAccessId);.%n");
        }
        return result;
    }
    public static void terminateProgram(byte sysThreadId) {
        try {
            Java_zinc_stemisphore.INSTANCE.terminateProgram(sysThreadId);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : terminateProgram(byte sysThreadId).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : terminateProgram(byte sysThreadId).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : terminateProgram(sysThreadId);.%n");
        }
    }
}