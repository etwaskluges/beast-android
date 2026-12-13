# Archived Beast backend

This directory contains the latest surviving PHP snapshot. It shows how the app handled registration, level unlocks, version reports, and uploads. Each PHP entry point loads `db_config.php`, which rejects HTTP requests. The scripts use legacy MySQL functions and expect tables whose full schema is missing from the archive.

## Configuration

[.env.example](.env.example) lists the four environment variables read by the process through `getenv()`. To inspect the connection configuration locally, set these variables in your shell or use your own tool to load an `.env` file. The application does not load that file automatically. The configuration reports missing or empty variables by name.

The original code had credentials in several places, including registration, version reporting, and the admin query. Those connections now share the same configuration. The historical device identifiers and the sample points record associated with them were removed.
