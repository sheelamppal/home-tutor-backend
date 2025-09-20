document.addEventListener("DOMContentLoaded", function () {
  // ---- NAVBAR LINKS REDIRECT ----
  const studentLink = document.getElementById("navStudent");
  const tutorLink = document.getElementById("navTutor");

  if (studentLink) {
    studentLink.addEventListener("click", function (e) {
      e.preventDefault();
      window.location.href = "demo_registeration.html?type=student";
    });
  }

  if (tutorLink) {
    tutorLink.addEventListener("click", function (e) {
      e.preventDefault();
      window.location.href = "demo_registeration.html?type=tutor";
    });
  }

  // ---- TUITION JOBS CARD CLICK ----
  // ---- TUITION JOBS CARD CLICK ----
  const tutorBox = document.getElementById("tutorBox");
  const tutorBtn = document.getElementById("tutorBtn");

  if (tutorBox) {
    tutorBox.addEventListener("click", function (e) {
      // agar card pe click kiya but button pe specifically nahi
      if (!e.target.closest("#tutorBtn")) {
        window.location.href = "demo_registeration.html?type=tutor";
      }
    });
  }

  if (tutorBtn) {
    tutorBtn.addEventListener("click", function () {
      window.location.href = "demo_registeration.html?type=tutor";
    });
  }

  // ---- FORM TOGGLE LOGIC (on demo_registration.html) ----
  const params = new URLSearchParams(window.location.search);
  const type = params.get("type");

  const studentForm = document.getElementById("studentForm");
  const tutorForm = document.getElementById("tutorForm");

  if (studentForm && tutorForm) {
    // toggle via radio
    document.querySelectorAll('input[name="formType"]').forEach((radio) => {
      radio.addEventListener("change", function () {
        if (this.value === "student") {
          studentForm.style.display = "block";
          tutorForm.style.display = "none";
        } else {
          studentForm.style.display = "none";
          tutorForm.style.display = "block";
        }
      });
    });

    // auto select by URL param
    if (type === "student") {
      document.querySelector('input[value="student"]').checked = true;
      studentForm.style.display = "block";
      tutorForm.style.display = "none";
    } else if (type === "tutor") {
      document.querySelector('input[value="tutor"]').checked = true;
      studentForm.style.display = "none";
      tutorForm.style.display = "block";
    }
  }

  // ---- SEARCH FORM LOGIC ----
  const searchForm = document.getElementById("searchForm");
  if (searchForm) {
    searchForm.addEventListener("submit", function (e) {
      e.preventDefault();

      let city = document.getElementById("city").value;
      let type = document.getElementById("type").value;
      let keyword = document.getElementById("keyword").value;

      if (city === "Select City" || !city) {
        alert("Please select a city.");
        return;
      }

      document.getElementById(
        "result"
      ).innerHTML = `<h5>Showing results for <b>${type}</b> in <b>${city}</b> with keyword <b>${keyword}</b></h5>`;
    });
  }
});
