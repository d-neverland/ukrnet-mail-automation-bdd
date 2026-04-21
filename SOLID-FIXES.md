# S.O.L.I.D. Fixes

| Class | Problem | Solution |
| --- | --- | --- |
| `driver.WebDriverFactory` | Single Responsibility and Open/Closed principles were weakened because browser setup, option building, and concrete driver instantiation were all implemented in one class with branching logic. | Introduced `DriverCreator` plus browser-specific implementations (`ChromeDriverCreator`, `FirefoxDriverCreator`). `WebDriverFactory` now delegates creation to registered creators instead of owning every browser-specific detail. |
| `config.FrameworkConfig` | Global configuration access mixed property loading, environment resolution, parsing, and storage in static utility-style methods. | Converted `FrameworkConfig` into a Singleton with `getInstance()`, making one shared configuration object responsible for loaded framework settings during the run. |
| `pages.ComposePage` | The page object handled both compose-page behavior and rich text iframe/editor mechanics, which broke single responsibility. | Extracted editor interaction into `pages.components.RichTextEditor`, so `ComposePage` remains focused on compose form actions. |
| `tests.MailWorkflowTest` | The test class directly constructed page objects and contained the full business workflow, increasing coupling to low-level UI details. | Added `PageObjectFactory` and `MailWorkflow` service implementations. The test now delegates end-to-end draft/send behavior to a dedicated workflow abstraction. |
| `services.LoggingMailWorkflowDecorator` | Cross-cutting workflow logging would otherwise sit inside the main workflow implementation and make extensions harder. | Applied the Decorator pattern so logging can wrap mail workflow behavior without changing `DefaultMailWorkflow`. |
