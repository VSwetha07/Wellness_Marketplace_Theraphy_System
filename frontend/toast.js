// ============================================================
// toast.js - Replaces browser "localhost says" alert with sleek in-page notifications
// ============================================================

(function() {
  // Inject required CSS animations once
  const style = document.createElement('style');
  style.textContent = `
    @keyframes toastSlideIn {
      from {
        opacity: 0;
        transform: translateY(-20px) scale(0.95);
      }
      to {
        opacity: 1;
        transform: translateY(0) scale(1);
      }
    }
    @keyframes toastFadeOut {
      from {
        opacity: 1;
        transform: translateY(0) scale(1);
      }
      to {
        opacity: 0;
        transform: translateY(-15px) scale(0.95);
      }
    }
    .therapy-toast-container {
      position: fixed;
      top: 24px;
      right: 24px;
      z-index: 999999;
      display: flex;
      flex-direction: column;
      gap: 12px;
      max-width: 420px;
      width: calc(100vw - 48px);
      pointer-events: none;
    }
    .therapy-toast {
      pointer-events: auto;
      display: flex;
      align-items: center;
      gap: 12px;
      padding: 14px 18px;
      border-radius: 12px;
      color: #ffffff;
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
      font-size: 14px;
      line-height: 1.4;
      font-weight: 500;
      box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.25), 0 8px 10px -6px rgba(0, 0, 0, 0.15);
      animation: toastSlideIn 0.3s cubic-bezier(0.16, 1, 0.3, 1) forwards;
      cursor: pointer;
      user-select: none;
      border: 1px solid rgba(255, 255, 255, 0.15);
    }
    .therapy-toast-icon {
      font-size: 20px;
      flex-shrink: 0;
      line-height: 1;
    }
    .therapy-toast-msg {
      flex: 1;
      word-break: break-word;
    }
    .therapy-toast-close {
      font-size: 18px;
      opacity: 0.6;
      line-height: 1;
      padding-left: 4px;
      transition: opacity 0.2s;
    }
    .therapy-toast-close:hover {
      opacity: 1;
    }
  `;
  document.head ? document.head.appendChild(style) : document.addEventListener('DOMContentLoaded', () => document.head.appendChild(style));

  function getContainer() {
    let container = document.getElementById('therapy-toast-container');
    if (!container) {
      container = document.createElement('div');
      container.id = 'therapy-toast-container';
      container.className = 'therapy-toast-container';
      document.body.appendChild(container);
    }
    return container;
  }

  function showToast(message, type, duration = 3200) {
    if (!message) return;
    if (!document.body) {
      window.addEventListener('DOMContentLoaded', () => showToast(message, type, duration));
      return;
    }

    const lower = String(message).toLowerCase();

    // Determine type automatically if not specified
    let toastType = type;
    if (!toastType) {
      if (lower.includes('success') || lower.includes('placed') || lower.includes('synced') || lower.includes('burned') || lower.includes('🎉') || lower.includes('✨') || lower.includes('✅') || lower.includes('🔥') || lower.includes('💪')) {
        toastType = 'success';
      } else if (lower.includes('fail') || lower.includes('error') || lower.includes('invalid') || lower.includes('could not') || lower.includes('not found') || lower.includes('cannot')) {
        toastType = 'error';
      } else if (lower.includes('please') || lower.includes('enter') || lower.includes('choose') || lower.includes('empty') || lower.includes('must be') || lower.includes('alert')) {
        toastType = 'warn';
      } else {
        toastType = 'info';
      }
    }

    // Config per type
    const config = {
      success: { bg: '#059669', icon: '✅' },
      error:   { bg: '#dc2626', icon: '⚠️' },
      warn:    { bg: '#d97706', icon: '🔔' },
      info:    { bg: '#2563eb', icon: 'ℹ️' }
    }[toastType] || { bg: '#1e293b', icon: 'ℹ️' };

    const container = getContainer();
    const toast = document.createElement('div');
    toast.className = 'therapy-toast';
    toast.style.backgroundColor = config.bg;

    const iconSpan = document.createElement('span');
    iconSpan.className = 'therapy-toast-icon';
    iconSpan.textContent = config.icon;

    const msgSpan = document.createElement('span');
    msgSpan.className = 'therapy-toast-msg';
    msgSpan.textContent = String(message).replace(/\\n/g, '\n');

    const closeSpan = document.createElement('span');
    closeSpan.className = 'therapy-toast-close';
    closeSpan.innerHTML = '&times;';

    toast.appendChild(iconSpan);
    toast.appendChild(msgSpan);
    toast.appendChild(closeSpan);

    container.appendChild(toast);

    let dismissed = false;
    const dismiss = () => {
      if (dismissed) return;
      dismissed = true;
      toast.style.animation = 'toastFadeOut 0.25s cubic-bezier(0.16, 1, 0.3, 1) forwards';
      setTimeout(() => {
        if (toast.parentNode) toast.parentNode.removeChild(toast);
      }, 250);
    };

    toast.addEventListener('click', dismiss);

    if (duration > 0) {
      setTimeout(dismiss, duration);
    }
  }

  // Globally replace window.alert to eliminate the browser "localhost says" dialog
  window.alert = function(msg) {
    showToast(msg);
  };

  window.showToast = showToast;
})();
