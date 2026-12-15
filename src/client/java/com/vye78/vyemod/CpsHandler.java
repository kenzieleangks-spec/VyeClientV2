package com.vye78.vyemod;

import java.util.ArrayDeque;
import java.util.Deque;

public class CpsHandler {

    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    private static boolean lastAttack = false;
    private static boolean lastUse = false;

    public static void onTick(boolean attackPressed, boolean usePressed) {
        long now = System.currentTimeMillis();

        if (attackPressed && !lastAttack) {
            leftClicks.add(now);
        }
        if (usePressed && !lastUse) {
            rightClicks.add(now);
        }

        lastAttack = attackPressed;
        lastUse = usePressed;

        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000) {
            leftClicks.pollFirst();
        }
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000) {
            rightClicks.pollFirst();
        }
    }

    public static int getLeftCps() {
        return leftClicks.size();
    }

    public static int getRightCps() {
        return rightClicks.size();
    }
}
