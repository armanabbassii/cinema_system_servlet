<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>

<html lang='en'>
<head>
    <meta charset='UTF-8'>
    <meta name='viewport' content='width=device-width, initial-scale=1.0'>
    <title>Add Movie - Cinema System</title>
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/addMovie.css">
</head>

<body>
<div class="container">
    <div class="subtitle">Add Movie</div>

    <form action="${pageContext.request.contextPath}/admin/add-movies"
          method="post"
          enctype="multipart/form-data">

        <!-- Title -->
        <div class="form-section">
            <h3>Title</h3>
            <div class="form-group">
                <input type="text" id="title" name="title" placeholder="Enter movie title" required>
            </div>
        </div>

        <!-- Movie Details -->
        <div class="form-section">
            <h3>Movie Details</h3>

            <div class="form-group">
                <label for="releaseDate">Release Date</label>
                <input type="date" id="releaseDate" name="releaseDate" required>
            </div>

            <div class="form-group">
                <label for="genre">Genre</label>
                <select id="genre" name="genre" required>
                    <option value="">Select Genre</option>
                    <option>Science Fiction</option>
                    <option>Action</option>
                    <option>Drama</option>
                    <option>Comedy</option>
                    <option>Horror</option>
                    <option>Romance</option>
                    <option>Thriller</option>
                    <option>Adventure</option>
                    <option>Fantasy</option>
                </select>
            </div>

            <div style="display: flex; gap: 20px;">
<%--                <div class="form-group" style="flex: 1;">--%>
<%--                    <label for="rating">Rating (0-10)</label>--%>
<%--                    <input type="number" id="rating" name="rating" min="0" max="10" step="0.1" required>--%>
<%--                </div>--%>
                <div class="form-group" style="flex: 1;">
                    <label for="duration">Duration (minutes)</label>
                    <input type="number" id="duration" name="duration" min="1" max="500" required>
                </div>
            </div>
        </div>

        <!-- Poster Image -->
        <div class="form-section">
            <h3>Poster Image</h3>
            <div class="form-group">
                <div class="file-input-wrapper">
                    <div class="file-input-label" id="fileLabel">Choose file: No file chosen</div>
                    <input type="file" id="posterImage" name="picturePart" accept="image/*" onchange="updateFileName(this)">
                </div>
            </div>
        </div>

        <!-- Actions -->
        <div class="form-actions">
            <button type="submit" class="btn btn-primary">Add Movie</button>
            <a href="${pageContext.request.contextPath}/admin/allMovies" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
</div>

<script>
    function updateFileName(input) {
        const fileLabel = document.getElementById('fileLabel');
        if (input.files.length > 0) {
            fileLabel.textContent = 'Selected: ' + input.files[0].name;
        } else {
            fileLabel.textContent = 'Choose file: No file chosen';
        }
    }
</script>
</body>
</html>
