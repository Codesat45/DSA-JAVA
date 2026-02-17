# UI/UX Guidelines - Web-Based Design

## Design System Overview

Salezx is designed as a **desktop-first web application** optimized for professional sales teams working on computers. The interface prioritizes efficiency, information density, and multi-tasking capabilities.

## Layout Architecture

### Primary Navigation
- **Sidebar Navigation** (left side, persistent)
  - Width: 240px (expanded), 64px (collapsed)
  - Collapsible with toggle button
  - Icons + labels when expanded
  - Icons only when collapsed
  - Active state with blue accent indicator
  - Sections: Dashboard, Leads, Calls, Tasks, Check-ins, Sales, Settings

### Header Bar
- **Fixed top header** across all pages
  - Height: 64px
  - Contains: Logo, Global search, Notifications, User profile
  - Global search with keyboard shortcut (Cmd/Ctrl+K)
  - Breadcrumb navigation for context

### Main Content Area
- **Flexible content region**
  - Full width minus sidebar
  - Padding: 24-32px
  - Max-width: None (utilize full screen)
  - Scrollable content area

### Secondary Panels
- **Slide-out panels** for quick actions
  - Right side overlay (400-600px width)
  - Used for: Quick add lead, Filters, Details view
  - Backdrop overlay with blur effect
  - Close on backdrop click or ESC key

## Screen Layouts

### Dashboard Layout
```
┌─────────────────────────────────────────────────────┐
│ Header: Logo | Search | Notifications | Profile     │
├──────┬──────────────────────────────────────────────┤
│      │ Dashboard Tabs: Leads | Calls | Check-in     │
│ Side │ ┌──────────┬──────────┬──────────┬─────────┐ │
│ bar  │ │ KPI Card │ KPI Card │ KPI Card │ KPI Card│ │
│      │ └──────────┴──────────┴──────────┴─────────┘ │
│      │ ┌─────────────────────┬─────────────────────┐ │
│      │ │  Large Chart/Graph  │  Secondary Chart    │ │
│      │ └─────────────────────┴─────────────────────┘ │
│      │ ┌───────────────────────────────────────────┐ │
│      │ │  Data Table with Pagination               │ │
│      │ └───────────────────────────────────────────┘ │
└──────┴──────────────────────────────────────────────┘
```

### Leads List Layout
```
┌─────────────────────────────────────────────────────┐
│ Header: Logo | Search | Notifications | Profile     │
├──────┬──────────────────────────────────────────────┤
│      │ Leads | Filters | Sort | [+ Add Lead]        │
│ Side │ ┌───────────────────────────────────────────┐ │
│ bar  │ │ Lead Table (Name | Contact | Status | ... )│ │
│      │ │ - Row 1                                   │ │
│      │ │ - Row 2 (with glow for hot leads)        │ │
│      │ │ - Row 3                                   │ │
│      │ │ [Pagination: 1 2 3 ... 10]               │ │
│      │ └───────────────────────────────────────────┘ │
└──────┴──────────────────────────────────────────────┘
```

### Lead Detail View (Split View)
```
┌─────────────────────────────────────────────────────┐
│ Header: Logo | Search | Notifications | Profile     │
├──────┬──────────────────────┬───────────────────────┤
│      │ Lead List (40%)      │ Lead Details (60%)    │
│ Side │ - Lead 1             │ ┌───────────────────┐ │
│ bar  │ - Lead 2 (selected)  │ │ Contact Info      │ │
│      │ - Lead 3             │ │ Property Details  │ │
│      │ - Lead 4             │ │ Activity Timeline │ │
│      │                      │ │ Tasks & Follow-ups│ │
│      │                      │ │ [Edit] [Call]     │ │
│      │                      │ └───────────────────┘ │
└──────┴──────────────────────┴───────────────────────┘
```

## Component Specifications

### Data Tables
- **Full-featured tables** for list views
  - Sticky header row
  - Sortable columns (click header)
  - Resizable columns (drag divider)
  - Row selection with checkboxes
  - Bulk actions toolbar when rows selected
  - Inline editing on double-click
  - Row hover state with action buttons
  - Pagination: 25/50/100 per page options
  - Density toggle: Comfortable/Compact

### Cards & Panels
- **KPI Cards** (Dashboard)
  - Size: 240px × 140px minimum
  - Grid layout: 4 columns on large screens
  - Hover effect: Subtle lift + glow
  - Click to drill down into details

- **Content Cards**
  - Padding: 20-24px
  - Border radius: 16px
  - Background: #121822
  - Border: 1px solid rgba(255,255,255,0.05)
  - Shadow on hover

### Forms & Inputs
- **Form Layout**
  - Two-column layout for wide forms
  - Single column for narrow panels
  - Label above input (not floating)
  - Helper text below input
  - Inline validation with icons

- **Input Fields**
  - Height: 40px (standard), 36px (compact)
  - Full width within container
  - Focus state: Blue border + glow
  - Error state: Red border + error message

### Modals & Dialogs
- **Modal Sizes**
  - Small: 400px width
  - Medium: 600px width
  - Large: 800px width
  - Full: 90vw width (for complex forms)

- **Modal Structure**
  - Header with title + close button
  - Scrollable content area
  - Fixed footer with actions
  - Backdrop: rgba(0,0,0,0.7) with blur

### Charts & Visualizations
- **Chart Containers**
  - Minimum height: 300px
  - Responsive width (fill container)
  - Legend: Right side or bottom
  - Tooltips on hover
  - Interactive: Click to filter/drill down

- **Chart Types**
  - Line charts: Trends over time
  - Bar charts: Comparisons
  - Pie/Donut: Distributions
  - Funnel: Sales pipeline stages
  - Area charts: Cumulative data

## Interaction Patterns

### Keyboard Shortcuts
- `Cmd/Ctrl + K`: Global search
- `Cmd/Ctrl + N`: New lead
- `Cmd/Ctrl + /`: Show shortcuts help
- `ESC`: Close modal/panel
- `Tab`: Navigate form fields
- `Enter`: Submit form
- `Arrow keys`: Navigate table rows

### Mouse Interactions
- **Single click**: Select item
- **Double click**: Edit inline or open detail
- **Right click**: Context menu
- **Hover**: Show tooltips and action buttons
- **Drag**: Reorder items (where applicable)

### Loading States
- **Skeleton loaders** for content areas
- **Spinner** for button actions
- **Progress bar** for file uploads
- **Shimmer effect** for loading cards

### Empty States
- **Illustration + message** for empty lists
- **Call-to-action button** to add first item
- **Helpful tips** for getting started

## Responsive Behavior

### Breakpoints
- **Desktop Large**: ≥1920px (full multi-column layout)
- **Desktop**: 1280px - 1919px (standard layout)
- **Laptop**: 1024px - 1279px (compact sidebar)
- **Tablet**: 768px - 1023px (collapsed sidebar, single column)
- **Mobile**: <768px (bottom navigation, stacked layout)

### Adaptation Strategy
1. **Desktop (primary)**: Full feature set, multi-column
2. **Laptop**: Slightly reduced spacing, 2-3 columns
3. **Tablet**: Single column, collapsed sidebar
4. **Mobile**: Bottom nav, stacked cards (fallback only)

## Accessibility

### Focus Management
- Visible focus indicators (blue outline)
- Logical tab order
- Focus trap in modals
- Skip to main content link

### Screen Reader Support
- Semantic HTML elements
- ARIA labels where needed
- Alt text for images
- Status announcements for dynamic content

### Color & Contrast
- WCAG AA compliance minimum
- Don't rely on color alone
- Use icons + text labels
- High contrast mode support

## Performance Guidelines

### Optimization
- Lazy load images and heavy components
- Virtual scrolling for long lists (>100 items)
- Debounce search inputs (300ms)
- Paginate large datasets
- Cache API responses

### Animation Performance
- Use CSS transforms (not position/size)
- Keep animations under 200ms
- Reduce motion for accessibility preferences
- GPU-accelerated animations only

## Design Tokens

### Spacing Scale
- xs: 4px
- sm: 8px
- md: 16px
- lg: 24px
- xl: 32px
- 2xl: 48px

### Typography Scale
- xs: 12px
- sm: 14px
- base: 16px
- lg: 18px
- xl: 20px
- 2xl: 24px
- 3xl: 30px

### Z-Index Layers
- base: 0
- dropdown: 1000
- sticky: 1020
- fixed: 1030
- modal-backdrop: 1040
- modal: 1050
- popover: 1060
- tooltip: 1070
