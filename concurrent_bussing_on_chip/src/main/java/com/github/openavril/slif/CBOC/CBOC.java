package com.github.openavril.slif.CBOC;

import libs.Java_zinc_stemisphore;

public class CBOC {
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
    public static byte[] generateBusTicket(byte sysThreadId, short busIdForRoute, byte departureAccessId, long departureJunctionId, long arrivalJunctionId, byte arrivalAccessId) {
        byte[] result = null;
        try {
            result = Java_zinc_stemisphore.INSTANCE.generateBusTicket(sysThreadId, busIdForRoute, departureAccessId, departureJunctionId, arrivalJunctionId, arrivalAccessId);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateBusTicket(byte sysThreadId, short busIdForRoute, byte departureAccessId, long departureJunctionId, long arrivalJunctionId, byte arrivalAccessId).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : generateBusTicket(byte sysThreadId, short busIdForRoute, byte departureAccessId, long departureJunctionId, long arrivalJunctionId, byte arrivalAccessId).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : generateBusTicket(byte sysThreadId, short busIdForRoute, byte departureAccessId, long departureJunctionId, long arrivalJunctionId, byte arrivalAccessId);.%n");
        }
        return result;
    }
    public static void load(byte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo) {
        try {
            Java_zinc_stemisphore.INSTANCE.load(sysThreadId, handle_Id, StemTicket, bytes_Cargo);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : load(byte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : load(bbyte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : load(byte sysThreadId, byte handle_Id, byte[] StemTicket, byte[] bytes_Cargo);.%n");
        }
    }
    public static void reInitialiseHandle(byte sysThreadId, byte handle_Id, byte MAX_NUMBER_OF_JUNCTIONS) {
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
    public static byte[] unload(byte sysThreadId, byte handle_Id, byte[] StemTicket) {
        byte[] result = null;
        try {
            result = Java_zinc_stemisphore.INSTANCE.unload(sysThreadId, handle_Id, StemTicket);
        } catch (NoClassDefFoundError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] StemTicket).%n");
        } catch (UnsatisfiedLinkError e) {
            System.out.printf("thread " + sysThreadId + " :: NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] StemTicket).%n");
        } catch (NullPointerException e) {
            throw new NullPointerException("NullPointerException : NoClassDefFoundError : IO_Stemisphore : unload(byte sysThreadId, byte handle_Id, byte[] StemTicket);.%n");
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