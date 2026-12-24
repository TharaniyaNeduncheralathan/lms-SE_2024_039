package lms.service;

import lms.controller.LibraryController;
import javax.swing.*;
import java.util.List;

public class ImportWorker extends SwingWorker<Integer, Integer> {
    private final LibraryController controller;
    private final JProgressBar progress;
    private final JButton button;
    private final Runnable refresh;
    private final java.util.function.Consumer<String> status;

    private static final String[][] BOOKS = {
            {"ID01", "Design Patterns", "Erich Gamma"},
            {"ID02", "The Pragmatic Programmer", "Andrew Hunt"},
            {"ID03", "Code Complete", "Steve McConnell"},
            {"ID04", "Java Concurrency in Practice", "Brian Goetz"},
            {"ID05", "Domain-Driven Design", "Eric Evans"},
            {"ID06", "Clean Architecture", "Robert C. Martin"},
            {"ID07", "Head First Design Patterns", "Eric Freeman"},
            {"ID08", "Algorithms", "Robert Sedgewick"},
            {"ID09", "Operating System Concepts", "Abraham Silberschatz"},
            {"ID10", "Database System Concepts", "Abraham Silberschatz"}
    };

    public ImportWorker(LibraryController controller,
                        JProgressBar progress,
                        JButton button,
                        Runnable refresh,
                        java.util.function.Consumer<String> status) {
        this.controller = controller;
        this.progress = progress;
        this.button = button;
        this.refresh = refresh;
        this.status = status;
    }

    @Override
    protected Integer doInBackground() throws Exception {
        int added = 0;

        for (int i = 0; i < BOOKS.length; i++) {
            if (isCancelled()) break;

            String[] book = BOOKS[i];
            if (controller.addSampleBook(book[0], book[1], book[2])) {
                added++;
            }

            Thread.sleep(400);
            publish((i + 1) * 100 / BOOKS.length);
        }
        return added;
    }

    @Override
    protected void process(List<Integer> values) {
        progress.setValue(values.get(values.size() - 1));
    }

    @Override
    protected void done() {
        button.setEnabled(true);
        try {
            int added = get();
            refresh.run();
            status.accept("Import finished: " + added + " new book(s)");
        } catch (Exception e) {
            status.accept("Import failed: " + e.getMessage());
        }
    }
}