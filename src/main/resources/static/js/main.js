function confirmDelete(form){
  return confirm('Bạn có chắc chắn muốn xóa?');
}

// Wait for document and all resources to fully load
window.addEventListener('load', function() {
  // Initialize Bootstrap tooltips
  var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
  var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
    return new bootstrap.Tooltip(tooltipTriggerEl);
  });

  // Initialize delete button functionality
  setupDeleteButtons();

  // Auto-hide alerts after 5 seconds
  setTimeout(function() {
    var alerts = document.querySelectorAll('.alert');
    alerts.forEach(function(alert) {
      if (bootstrap && bootstrap.Alert) {
        var bsAlert = new bootstrap.Alert(alert);
        bsAlert.close();
      }
    });
  }, 5000);

  // Add smooth animations
  const cards = document.querySelectorAll('.card');
  cards.forEach((card, index) => {
    card.style.opacity = '0';
    card.style.transform = 'translateY(20px)';
    setTimeout(() => {
      card.style.transition = 'all 0.3s ease';
      card.style.opacity = '1';
      card.style.transform = 'translateY(0)';
    }, index * 100);
  });
});

// Function to handle delete button functionality
function setupDeleteButtons() {
  const deleteBtns = document.querySelectorAll('.delete-btn');
  if (!deleteBtns.length) return;

  const deleteModal = document.getElementById('deleteModal');
  if (!deleteModal) return;

  const deleteForm = document.getElementById('deleteForm');
  const employeeName = document.getElementById('employeeName');

  deleteBtns.forEach(btn => {
    btn.addEventListener('click', function() {
      const employeeId = this.dataset.id; // Use dataset instead of getAttribute
      const employeeNameText = this.dataset.name; // Use dataset instead of getAttribute

      console.log('Employee ID:', employeeId); // Debug log
      console.log('Employee Name:', employeeNameText); // Debug log

      if (employeeName) {
        employeeName.textContent = employeeNameText;
      }

      if (deleteForm) {
        deleteForm.setAttribute('action', '/employees/' + employeeId + '/delete');
      }

      // Make sure bootstrap is available before using it
      if (typeof bootstrap !== 'undefined') {
        const modal = new bootstrap.Modal(deleteModal);
        modal.show();
      } else {
        // Fallback to confirm dialog
        if (confirm('Bạn có chắc chắn muốn xóa nhân viên "' + employeeNameText + '"?')) {
          const form = document.createElement('form');
          form.method = 'POST';
          form.action = '/employees/' + employeeId + '/delete';
          document.body.appendChild(form);
          form.submit();
          document.body.removeChild(form);
        }
      }
    });
  });
}

// Function to delete employee using an AJAX call (alternative approach)
function deleteEmployee(id, name) {
  if (confirm('Bạn có chắc chắn muốn xóa nhân viên "' + name + '"?')) {
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = '/employees/' + id + '/delete';
    document.body.appendChild(form);
    form.submit();
    document.body.removeChild(form);
  }
}
