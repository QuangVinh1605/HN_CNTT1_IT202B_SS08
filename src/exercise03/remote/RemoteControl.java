package exercise03.remote;


import exercise03.command.Command;

import java.util.Stack;

public class RemoteControl {
    private Command[] slots = new Command[10];
    private Stack<Command> history = new Stack<>();

    public void setCommand(int slot, Command command) {
        slots[slot] = command;
        System.out.println("Đã gán command cho nút " + slot);
    }

    public void pressButton(int slot) {
        if (slots[slot] != null) {
            slots[slot].execute();
            history.push(slots[slot]);
        } else {
            System.out.println("Chưa gán command!");
        }
    }

    public void pressUndo() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            last.undo();
        } else {
            System.out.println("Không có gì để undo!");
        }
    }
}
