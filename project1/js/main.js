    $("#loginButton").text("Logout");
    $("#loginButton").off("click"); // Remove any previous click handlers
    $("#loginButton").click(function() {
        // Perform logout action
        fetch("http://localhost:8080/project1/logout", {
            method: "POST"
        })
        .then(response => response.json())
        .then(data => {
            console.log("Logout successful:", data);
            userLoggedIn=false;
            window.location.href = "index.jsp";
        })
        .catch(error => {
            console.error("Logout failed:", error);
        });
    });
