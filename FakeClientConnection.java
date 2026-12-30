package com.example.botymod;

import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;

/**
 * "Udawane" polaczenie sieciowe - udaje przed serwerem, ze bot jest polaczony,
 * ale w rzeczywistosci nie wysyla zadnych pakietow przez siec (bot i tak stoi
 * w miejscu, wiec nie musi widziec swiata).
 *
 * To najbardziej "kruchy" fragment calego moda pod wzgledem zgodnosci wersji -
 * konstruktor ClientConnection bywa zmieniany w kolejnych snapshotach Minecrafta.
 * Jesli IDE zglosi blad tutaj, sprawdz dekompilowane zrodla ClientConnection
 * dla swojej wersji (Loom pobiera je automatycznie przy imporcie projektu).
 */
public class FakeClientConnection extends ClientConnection {

    public FakeClientConnection() {
        super(NetworkSide.SERVERBOUND);
    }

    // Celowo nie nadpisujemy wysylania pakietow - domyslna implementacja
    // proby wyslania czegos przez "zerwane" polaczenie jest wystarczajaca,
    // zeby bot po prostu stal w miejscu i nie powodowal bledow w logu.
}
