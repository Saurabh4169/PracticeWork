const express = require("express");
const app = express();

let port = 8080;

app.listen(port, () => {
   console.log(`App is listening on port ${port}`);
});

// root route
app.get("/", (req, res) => {
   res.send("You contacted root path");
});

// apple route
app.get("/apple", (req, res) => {
   res.send("You are on apple path");
});

// dynamic apple route (example: /apple/red)
app.get("/apple/:fruit", (req, res) => {
   res.send(`Apple path with fruit: ${req.params.fruit}`);
});

// fallback route (for all unknown paths)
app.use((req, res) => {
   res.status(404).send("This page doesn't exist");
});
