---
name: HydroMate
colors:
  surface: '#f7f9fb'
  surface-dim: '#d8dadc'
  surface-bright: '#f7f9fb'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f2f4f6'
  surface-container: '#eceef0'
  surface-container-high: '#e6e8ea'
  surface-container-highest: '#e0e3e5'
  on-surface: '#191c1e'
  on-surface-variant: '#404850'
  inverse-surface: '#2d3133'
  inverse-on-surface: '#eff1f3'
  outline: '#707881'
  outline-variant: '#bfc7d1'
  surface-tint: '#006399'
  primary: '#005d90'
  on-primary: '#ffffff'
  primary-container: '#0077b6'
  on-primary-container: '#f3f7ff'
  inverse-primary: '#94ccff'
  secondary: '#2a6671'
  on-secondary: '#ffffff'
  secondary-container: '#aee9f5'
  on-secondary-container: '#2f6b75'
  tertiary: '#006176'
  on-tertiary: '#ffffff'
  tertiary-container: '#007c95'
  on-tertiary-container: '#ecf9ff'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#cde5ff'
  primary-fixed-dim: '#94ccff'
  on-primary-fixed: '#001d32'
  on-primary-fixed-variant: '#004b74'
  secondary-fixed: '#b1ecf8'
  secondary-fixed-dim: '#95d0dc'
  on-secondary-fixed: '#001f24'
  on-secondary-fixed-variant: '#054e58'
  tertiary-fixed: '#b3ebff'
  tertiary-fixed-dim: '#4cd6fb'
  on-tertiary-fixed: '#001f27'
  on-tertiary-fixed-variant: '#004e5f'
  background: '#f7f9fb'
  on-background: '#191c1e'
  surface-variant: '#e0e3e5'
typography:
  display-lg:
    fontFamily: Inter
    fontSize: 57px
    fontWeight: '700'
    lineHeight: 64px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: Inter
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
  headline-md:
    fontFamily: Inter
    fontSize: 28px
    fontWeight: '600'
    lineHeight: 36px
  title-lg:
    fontFamily: Inter
    fontSize: 22px
    fontWeight: '500'
    lineHeight: 28px
  body-lg:
    fontFamily: Inter
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
    letterSpacing: 0.5px
  body-md:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '400'
    lineHeight: 20px
    letterSpacing: 0.25px
  label-lg:
    fontFamily: Inter
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.1px
  headline-lg-mobile:
    fontFamily: Inter
    fontSize: 28px
    fontWeight: '700'
    lineHeight: 34px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 8px
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  gutter: 16px
  margin-mobile: 16px
  margin-desktop: 64px
---

## Brand & Style

The design system is engineered for a "Clean, Clinical yet Friendly" experience, positioning the product as a reliable health companion. The brand personality is rooted in professional wellness—combining the precision of a medical utility with the approachability of a lifestyle coach. 

The visual style follows a **Corporate / Modern** aesthetic, specifically a high-fidelity implementation of Material Design 3. It leverages heavy whitespace, a systematic grid, and familiar interaction patterns to reduce cognitive load. The goal is to evoke feelings of clarity, refreshment, and disciplined health through a structured, unobtrusive interface.

## Colors

The palette is derived from aquatic tones to reinforce the hydration narrative. 
- **Primary (#0077B6):** Used for key actions, active states, and brand-heavy components like the Floating Action Button.
- **Secondary (#ADE8F4):** A soft sky blue utilized for surface containers, chips, and progress track backgrounds to maintain a light, airy feel.
- **Tertiary/Accent (#00B4D8):** A refreshing teal used specifically for achievements, milestones, and positive reinforcement.
- **Neutral (#F8FAFC):** A slightly cool-tinted white for backgrounds to reduce eye strain compared to pure hex-white, maintaining the clinical cleanliness.

## Typography

This design system utilizes **Inter** across all levels to ensure maximum legibility and a systematic, utilitarian feel. 
- **Headlines:** Set in bold weights to provide clear hierarchy for progress tracking and daily totals.
- **Body:** Standardized on a 16px base for comfort, with slightly increased line height to improve readability in a clinical context.
- **Numerical Data:** For water volume (e.g., "2500ml"), use the Display or Headline-Large roles to celebrate progress.

## Layout & Spacing

The design system employs a **Fluid Grid** model based on an 8px spacing rhythm. 
- **Mobile:** A 4-column grid with 16px margins and 16px gutters.
- **Tablet/Desktop:** A 12-column grid with a maximum content width of 1200px.
- **Rhythm:** Vertical spacing between cards should be 16px (md), while internal card padding should be 24px (lg) to emphasize a spacious, premium wellness feel.

## Elevation & Depth

Hierarchy is established through **Tonal Layers** supplemented by Material 3's ambient shadows. 
- **Surface Level 0:** The main background (#F8FAFC).
- **Surface Level 1:** Cards and containers use a white surface with a very subtle 2% primary color tint to create a "lifted" look.
- **Shadows:** Use extra-diffused, low-opacity shadows (Blur: 8px, Y: 2px, Opacity: 0.05) to maintain the "soft" clinical aesthetic. Avoid high-contrast shadows to keep the interface approachable.
- **Glassmorphism:** Reserved strictly for the Bottom Navigation Bar and Top App Bar, using a background blur (12px) to suggest a modern, high-tech layer over the content.

## Shapes

The design system uses a **Rounded** shape language. 
- **Components:** Standard buttons and input fields use a 0.5rem (8px) radius. 
- **Cards:** Use the `rounded-lg` token (1rem / 16px) to appear softer and more welcoming.
- **Progress Containers:** Circular indicators (rings) are used for primary metrics.
- **FAB:** The Floating Action Button follows the Material 3 standard of a rounded-square (16px radius) to ensure it remains the primary focal point for logging.

## Components

- **Buttons:** Primary buttons use the Deep Water Blue background with white text. Secondary buttons use a tonal sky blue background with primary blue text.
- **Progress Rings:** Large, center-aligned circular indicators for the daily goal. Use a stroke width of 12px with the secondary color as the track and the primary color as the progress fill.
- **Material Cards:** Used for water logs and statistics. Cards should feature a 1px border in a very light neutral gray (#E2E8F0) in addition to the soft elevation.
- **Floating Action Button (FAB):** Positioned bottom-right, featuring a '+' icon or a water drop icon. It uses the primary blue for high visibility.
- **Bottom Navigation:** Uses clean, 2px stroke icons with labels. Active states are indicated by a tonal pill-shaped background behind the icon.
- **Input Fields:** Outlined style with a 0.5rem radius, using a subtle blue focus ring to align with the brand.
- **Chips:** Used for quick-select water volumes (e.g., "250ml", "500ml"). These should be pill-shaped with the secondary sky blue background.