# MainPOS NetBeans

Open this folder in NetBeans as a Maven project, wait for the project scan to finish, then choose **Run Project** (F6).

Before running, start the XAMPP MySQL/MariaDB server on port `8111` and make sure the `aplikasi_pos` schema is available. The project includes `aplikasi_pos.sql` for initializing the schema.

The default connection is `127.0.0.1:8111`, database `aplikasi_pos`, user `root`, with an empty password. If your database uses a password, set `POS_DB_PASSWORD` in the environment inherited by NetBeans before starting it.
