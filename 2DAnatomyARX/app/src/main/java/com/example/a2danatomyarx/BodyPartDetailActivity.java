package com.example.a2danatomyarx;



import android.content.Intent;

import android.os.Bundle;

import android.view.View;

import android.widget.Button;

import android.widget.EditText;

import android.widget.ImageView;

import android.widget.TextView;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;



import java.io.BufferedReader;

import java.io.FileInputStream;

import java.io.FileOutputStream;

import java.io.InputStreamReader;

import java.util.HashSet;

import java.util.Set;



public class BodyPartDetailActivity extends AppCompatActivity {



    TextView bodyPartText;

    ImageView bodyPartImage;

    TextView bodyPartDescription;

    TextView notesIcon; // Corrected to TextView

    TextView bookmarkIcon; // Corrected to TextView

    EditText notesEditText;

    Button saveNoteButton;



// For Bookmarks - ONLY ONE DECLARATION FOR THESE CONSTANTS IS NEEDED HERE

    private static final String BOOKMARKS_PREFS = "BookmarksPrefs";

    private static final String BOOKMARKS_KEY = "bookmarks";



    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_body_part_detail);



// Initialize the views

        bodyPartText = findViewById(R.id.bodyPartText);

        bodyPartImage = findViewById(R.id.bodyPartImage);

        bodyPartDescription = findViewById(R.id.bodyPartDescription);

        notesIcon = findViewById(R.id.notesIcon);

        bookmarkIcon = findViewById(R.id.bookmarkIcon);

        notesEditText = findViewById(R.id.notesEditText);

        saveNoteButton = findViewById(R.id.saveNoteButton);



// Get the body part name passed from SelectBodyPartActivity

        Intent intent = getIntent();

        final String bodyPartName = intent.getStringExtra("BODY_PART_NAME");



// Set the body part name in the TextView

        bodyPartText.setText(bodyPartName);



// Display the image and description based on the selected body part

        switch (bodyPartName) {

            case "Brain":

                bodyPartImage.setImageResource(R.drawable.brain); // Set image for Brain

                bodyPartDescription.setText("Frontal Lobe: The frontal lobe is involved in higher cognitive functions such as decision-making, problem-solving, emotional regulation, and planning. It also plays a significant role in personality, social behavior, and communication. It controls impulse behavior and managing attention. Damage here can cause changes in personality and executive dysfunction.\n\n"

                        + "Precentral Gyrus: The precentral gyrus controls voluntary movement. It houses the primary motor cortex, which sends signals to muscles for coordinated movements. It has a representation for different body parts, and damage can result in weakness or paralysis.\n\n"

                        + "Postcentral Gyrus: The postcentral gyrus processes sensory input from the body. It handles touch sensation, proprioception, and spatial orientation. It helps with pain, temperature sensation, and tactile processing.\n\n"

                        + "Parietal Lobe: The parietal lobe integrates sensory information and helps with spatial awareness and manipulation of objects. It plays a role in math, spatial relationships, and coordinating movements. Damage can impair spatial understanding and navigation.\n\n"

                        + "Central Sulcus: The central sulcus separates the motor and sensory areas of the brain. It distinguishes motor functions (from the motor cortex) and sensory functions (from the somatosensory cortex). Damage here can cause both motor and sensory deficits.\n\n"

                        + "Temporal Lobe: The temporal lobe processes auditory information and is involved in language comprehension, memory formation, and emotional regulation. It contains Wernicke's area (for speech understanding) and helps process emotions through the amygdala.\n\n"

                        + "Cerebellum: The cerebellum helps with the coordination of voluntary movements and balance. It refines actions, ensuring smooth motor coordination. Damage to the cerebellum can cause poor coordination, unsteady movements, and imbalance.");

                break;

            case "Heart":

                bodyPartImage.setImageResource(R.drawable.heart); // Set image for Heart

                bodyPartDescription.setText(

                        "Aorta: The aorta is the largest artery in the body. It originates from the left ventricle of the heart and extends down to the abdomen, distributing oxygenated blood to all parts of the body through systemic circulation.\n\n" +

                                "Aortic Valve: The aortic valve is a one-way valve located between the left ventricle and the aorta. It prevents the backflow of oxygenated blood from the aorta into the left ventricle during diastole (when the heart relaxes and fills with blood).\n\n" +

                                "Superior Vena Cava: The superior vena cava is a large vein that carries deoxygenated blood from the upper half of the body (head, arms, and upper torso) to the right atrium of the heart. It's one of the two main vena cava veins.\n\n" +

                                "Right Pulmonary Artery: The right pulmonary artery carries deoxygenated blood from the right ventricle of the heart to the right lung. Unlike most arteries, pulmonary arteries carry deoxygenated blood.\n\n" +

                                "Right Pulmonary Veins: The right pulmonary veins carry oxygenated blood from the right lung back to the left atrium of the heart. These are among the few veins that carry oxygenated blood.\n\n" +

                                "Right Atrium: The right atrium is the upper right chamber of the heart. It receives deoxygenated blood from the body via the superior and inferior vena cava and pumps it into the right ventricle.\n\n" +

                                "Right AV Valve (Tricuspid Valve): The right atrioventricular (AV) valve, also known as the tricuspid valve, is located between the right atrium and the right ventricle. It has three cusps and prevents the backflow of blood into the right atrium when the right ventricle contracts.\n\n" +

                                "Right Ventricle: The right ventricle is the lower right chamber of the heart. It receives deoxygenated blood from the right atrium and pumps it into the pulmonary artery, which sends it to the lungs for oxygenation.\n\n" +

                                "Inferior Vena Cava: The inferior vena cava is a large vein that carries deoxygenated blood from the lower half of the body (legs, abdomen, and lower torso) to the right atrium of the heart. It is the largest vein in the human body.\n\n" +

                                "Pulmonary Valve: The pulmonary valve (or pulmonic valve) is located between the right ventricle and the pulmonary artery. It prevents the backflow of deoxygenated blood from the pulmonary artery into the right ventricle during diastole.\n\n" +

                                "Left Ventricle: The left ventricle is the lower left chamber of the heart. It receives oxygenated blood from the left atrium and pumps it into the aorta, which distributes it to the entire body. It has the thickest muscular wall of all heart chambers.\n\n" +

                                "Left AV Valve (Mitral Valve/Bicuspid Valve): The left atrioventricular (AV) valve, commonly known as the mitral valve or bicuspid valve, is located between the left atrium and the left ventricle. It has two cusps and prevents the backflow of blood into the left atrium when the left ventricle contracts.\n\n" +

                                "Left Atrium: The left atrium is the upper left chamber of the heart. It receives oxygenated blood from the lungs via the pulmonary veins and pumps it into the left ventricle.\n\n" +

                                "Left Pulmonary Veins: The left pulmonary veins carry oxygenated blood from the left lung back to the left atrium of the heart. Like the right pulmonary veins, they are unique in carrying oxygenated blood towards the heart.\n\n" +

                                "Left Pulmonary Artery: The left pulmonary artery carries deoxygenated blood from the right ventricle of the heart to the left lung. It branches off the main pulmonary artery."



                );

                break;

            case "Hand":

                bodyPartImage.setImageResource(R.drawable.hand); // Set image for Hand

                bodyPartDescription.setText(

                        "Knuckle: A knuckle is a joint of a finger, especially one of the joints where the fingers bend when a fist is made. These joints are crucial for the flexibility and grasping ability of the hand.\n\n" +

                                "Fist: A fist is a hand with the fingers curled tightly into the palm, often used for striking or holding. It demonstrates the combined action of multiple bones, joints, and muscles in the hand and wrist.\n\n" +

                                "Fingernail: A fingernail is a hard, protective plate made of keratin that covers the dorsal (back) surface of the tip of each finger. It protects the fingertip, aids in picking up small objects, and can be used for scratching.\n\n" +

                                "Thumb: The thumb is the first and shortest digit of the hand, capable of opposition, meaning it can be moved to touch other fingers. This opposable thumb is critical for grasping, manipulating tools, and performing fine motor skills.\n\n" +

                                "Index Finger: The index finger (or forefinger) is the second digit of the hand, located between the thumb and the middle finger. It is frequently used for pointing, indicating, and fine manipulation.\n\n" +

                                "Middle Finger: The middle finger is the third and usually the longest digit of the hand, located between the index and ring fingers. It contributes significantly to the overall grip strength and dexterity of the hand.\n\n" +

                                "Ring Finger: The ring finger is the fourth digit of the hand, located between the middle finger and the little finger. It is often associated with wearing rings.\n\n" +

                                "Little Finger: The little finger (or pinky finger) is the fifth and smallest digit of the hand, located on the ulnar side. Despite its size, it plays an important role in grip strength, especially when closing the hand tightly.\n\n" +

                                "Palm: The palm is the inner surface of the hand between the wrist and the base of the fingers. It is characterized by its distinct skin creases and is essential for gripping, touching, and manipulating objects.\n\n" +

                                "Wrist: The wrist is the joint connecting the hand to the forearm, composed of eight carpal bones arranged in two rows. It allows for a wide range of movements including flexion, extension, and circular rotation of the hand.\n\n" +

                                "Forearm: The forearm is the part of the arm extending from the elbow to the wrist, consisting of two bones: the radius and the ulna. It allows for pronation and supination (rotation) of the hand and wrist movements.\n\n" +

                                "Elbow: The elbow is the hinge joint connecting the upper arm (humerus) to the forearm (radius and ulna). It allows for flexion and extension movements of the forearm.\n\n" +

                                "Upper Arm: The upper arm is the part of the arm extending from the shoulder to the elbow, containing the humerus bone. It houses major muscles like the biceps and triceps, responsible for movements at the shoulder and elbow joints.\n\n" +

                                "Armpit: The armpit (or axilla) is the area directly under the joint where the arm connects to the shoulder. It contains important blood vessels, nerves, and lymph nodes, and is an area of significant sweat gland concentration.\n\n" +

                                "Shoulder: The shoulder is the joint complex connecting the arm to the trunk of the body, formed by the humerus, scapula (shoulder blade), and clavicle (collarbone). It is one of the most mobile joints in the body, allowing for a wide range of arm movements.\n\n" +

                                "Bicep: The biceps brachii is a large muscle located on the front of the upper arm. Its primary functions are to flex the elbow (bend the arm) and supinate the forearm (rotate the palm upwards).\n\n"

                );

                break;

            case "Face":

                bodyPartImage.setImageResource(R.drawable.face); // Set image for Face

                bodyPartDescription.setText(

                        "Hair: Hair is a protein filament that grows from follicles found in the dermis, or skin. It's primarily composed of keratin. Its main functions include protection from UV radiation and insulation, but it also plays a significant role in personal appearance and social signaling.\n\n" +

                                "Temple: The temple is the flat, triangular area on either side of the head, located behind the eye and between the forehead and the ear. It's a relatively thin part of the skull, covering the temporal lobe of the brain. It's involved in providing structural support to the cranium.\n\n" +

                                "Eye: The eye is a complex organ of sight. It detects light and converts it into electrochemical impulses in neurons. The eye includes structures like the cornea, iris, pupil, lens, retina, and optic nerve, all working together to form images that are sent to the brain for interpretation.\n\n" +

                                "Ear: The ear is the organ of hearing and balance. It's divided into three main parts: the outer ear (which collects sound waves), the middle ear (which transmits vibrations), and the inner ear (which converts vibrations into nerve signals and helps maintain balance).\n\n" +

                                "Mouth: The mouth is the opening through which food is taken in and from which sounds are emitted. It contains structures like the lips, tongue, teeth, and palate, which are essential for mastication (chewing), speech, and taste perception.\n\n" +

                                "Forehead: The forehead is the area of the head above the eyebrows and below the hairline. It's primarily formed by the frontal bone of the skull. It protects the frontal lobe of the brain and is also involved in facial expressions.\n\n" +

                                "Eyebrow: Eyebrows are a strip of hair growing above each eye. Their primary function is to protect the eyes from sweat, rain, and debris. They also play a significant role in facial expression and communication.\n\n" +

                                "Nose: The nose is the organ of smell and a primary passage for air into and out of the lungs. It contains olfactory receptors for sensing odors and its internal structure filters, warms, and humidifies inhaled air before it reaches the respiratory system.\n\n" +

                                "Cheek: The cheeks form the fleshy side parts of the face below the eyes and between the nose and ears. They provide shape to the face, assist in mastication by holding food, and contribute to various facial expressions.\n\n" +

                                "Chin: The chin is the prominent part of the face below the mouth, formed by the mental protuberance of the mandible (lower jawbone). It plays a role in facial aesthetics and provides support for the lower lip.\n\n" +

                                "Eyelash: Eyelashes are stiff hairs growing at the edge of the eyelids. Their main function is to protect the eye from dust and debris, acting as a filter. They are also sensitive to touch, triggering a blink reflex.\n\n" +

                                "Eyeball: The eyeball is the spherical structure responsible for vision, located within the eye socket. It contains the retina (which senses light), the lens (which focuses light), and other crucial components that convert light into visual information.\n\n" +

                                "Pupil: The pupil is the black circular opening in the center of the iris that regulates the amount of light entering the eye. It constricts in bright light and dilates in dim light to control light intensity reaching the retina.\n\n" +

                                "Iris: The iris is the colored part of the eye that surrounds the pupil. It contains muscles that control the size of the pupil, thus regulating the amount of light entering the eye and playing a crucial role in vision clarity and depth of field.\n\n" +

                                "Lip: Lips are the soft, movable outer folds of the mouth. They are crucial for eating, speaking, and forming facial expressions. They are highly sensitive due to a large number of nerve endings.\n\n" +

                                "Tooth: Teeth are hard, calcified structures found in the mouth that are used for chewing food and aiding in speech. Humans typically have two sets of teeth: deciduous (baby) teeth and permanent teeth, each with different shapes for various functions like biting, tearing, and grinding.\n\n" +

                                "Tongue: The tongue is a muscular organ in the mouth covered with taste buds. It's essential for tasting, chewing, swallowing food, and articulating speech. Its flexibility allows for precise movements required for these functions.\n\n"

                );

                break;

            case "Eye":

                bodyPartImage.setImageResource(R.drawable.eye); // Set image for Face

                bodyPartDescription.setText("Cornea: The transparent front part of the eye that helps focus light. \n" +

                        "Iris: The colored part of the eye that controls the size of the pupil. \n" +

                        "Pupil: The opening in the center of the iris that allows light to enter the eye. \n" +

                        "Lens: A transparent structure behind the pupil that further focuses light onto the retina. \n" +

                        "Retina: The light-sensitive tissue at the back of the eye that converts light into electrical signals. \n" +

                        "Optic nerve: The nerve that carries the electrical signals from the retina to the brain.");

                break;







            case "Nose":

                bodyPartImage.setImageResource(R.drawable.nose); // Set image for Hand

                bodyPartDescription.setText("The outside parts of your nose (the parts you can see) consist of bone, cartilage and fatty tissue. They include your:\n" +

                        "\n" +

                        "Nasal root: The top part of your nose located between your eyebrows, where your nose connects to your face.\n" +

                        "Nasal apex: The bottom part of your nose that houses your nostrils and tapers off into a rounded tip.\n" +

                        "Nasal dorsum: The middle part of your nose, between your nasal root and nasal apex.\n" +

                        "The inside of your nose has several complex structures, too, including:\n" +

                        "\n" +

                        "Cilia: These tiny, hairlike structures trap dirt and particles. Then, they move those particles toward your nostrils, and eventually out of your body. Cilia differ from nose hairs. You have them throughout your respiratory tract.\n" +

                        "Nasal cavities: These are hollow spaces where air flows in and out. You have two of them — one on each side. Mucus membranes line your nasal cavities.\n" +

                        "Nerve cells: These cells communicate with your brain and give you your sense of smell.\n" +

                        "Nose hairs: The hairs inside your nose trap dirt and dust that would otherwise end up in your nasal passages.\n" +

                        "Nostrils (nares): Your nostrils are holes that lead to your nasal cavities.\n" +

                        "Paranasal sinuses: These air-filled pockets connect to your nasal cavities. They produce the mucus that keeps your nose moist.\n" +

                        "Septum: This is the bone and cartilage that separate your nasal cavities. The lower part of your septum sits between your nostrils.\n" +

                        "Turbinates (conchae): These folds warm and moisten air after you breathe it in. They also aid in nasal drainage. You have three pairs of turbinates along each of your nasal cavities.");

                break;





            case "Ear":

                bodyPartImage.setImageResource(R.drawable.ear); // Set image for Ear

                bodyPartDescription.setText("Helix: The outer rim of the ear, which helps to define the shape of the ear. \n" +

                        "Darwin’s tubercle: A small bump on the upper edge of the ear, thought to be a vestigial structure. \n" +

                        "Scapha: The shallow groove that runs along the ear, forming the upper portion of the ear's bowl. \n" +

                        "Anthelix: The inner curved ridge of the ear, located inside the helix. \n" +

                        "Triangular fossa: The triangular depression found between the helix and the anthelix. \n" +

                        "Helical crus: A continuation of the helix forming a curve at the base of the ear. \n" +

                        "Cymba concha: The upper part of the ear's bowl that curves into the ear canal. \n" +

                        "Incisura: The notch that separates the cymba concha from the concha. \n" +

                        "Concha: The large, deep bowl that leads into the ear canal. \n" +

                        "External auditory meatus: The ear canal, which directs sound waves to the eardrum. \n" +

                        "Tragus: The small, rounded projection in front of the ear canal. \n" +

                        "Intertragal notch: The small notch or space between the tragus and antitragus. \n" +

                        "Antitragus: The small, raised area opposite the tragus, located on the lower part of the ear. \n" +

                        "Lobule: The soft, fleshy part of the ear, commonly referred to as the earlobe.");

                break;







            case "Lungs":

                bodyPartImage.setImageResource(R.drawable.lungs); // Set image for Lungs

                bodyPartDescription.setText("Thyroid Cartilage: A firm structure that forms part of the larynx, commonly known as the Adam’s apple. \n" +

                        "Cricoid Cartilage: A ring-shaped cartilage located below the thyroid cartilage, forming part of the larynx. \n" +

                        "Trachea: The windpipe, a tube that carries air from the larynx to the lungs. \n" +

                        "Right Primary Bronchus: The bronchus that leads air into the right lung. \n" +

                        "Left Primary Bronchus: The bronchus that leads air into the left lung. \n" +

                        "Upper Lobe Bronchus: The bronchus that supplies air to the upper lobe of the lung. \n" +

                        "Lower Lobe Bronchus: The bronchus that supplies air to the lower lobe of the lung. \n" +

                        "Right Lobe: The three sections of the right lung (upper, middle, and lower lobes). \n" +

                        "Left Lobe: The two sections of the left lung (upper and lower lobes), with a notch for the heart. \n" +

                        "Middle Lobe: The lobe located in the right lung, positioned between the upper and lower lobes. \n" +

                        "Notch for the Heart: The space in the left lung to accommodate the heart's position. \n" +

                        "Upper Lobe: The top section of both the left and right lungs, where oxygen is absorbed into the blood.");

                break;



            default:

                bodyPartImage.setImageResource(R.drawable.hand); // Default image (ensure this drawable exists, otherwise use a placeholder like R.drawable.ic_launcher_background)

                bodyPartDescription.setText("Information about this body part is not available.");

        }



// Show/Hide notes editor when Notes icon is clicked

        notesIcon.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View v) {

// Toggle visibility

                if (notesEditText.getVisibility() == View.GONE) {

                    notesEditText.setVisibility(View.VISIBLE);

                    saveNoteButton.setVisibility(View.VISIBLE);

// Load existing note if any when showing the editor

                    notesEditText.setText(readNoteFromStorage(bodyPartName));

                } else {

                    notesEditText.setVisibility(View.GONE);

                    saveNoteButton.setVisibility(View.GONE);

                }

            }

        });



// Save note when Save button is clicked

        saveNoteButton.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View v) {

                String note = notesEditText.getText().toString().trim(); // Trim whitespace

                if (!note.isEmpty()) {

// Save the note to internal storage

                    saveNoteToStorage(note, bodyPartName);



// Show confirmation

                    Toast.makeText(BodyPartDetailActivity.this, "Note Saved!", Toast.LENGTH_SHORT).show();



// Hide input fields after saving

                    notesEditText.setVisibility(View.GONE);

                    saveNoteButton.setVisibility(View.GONE);





                } else {

                    Toast.makeText(BodyPartDetailActivity.this, "Note cannot be empty.", Toast.LENGTH_SHORT).show();

                }

            }

        });



// Bookmarks feature:

        bookmarkIcon.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View v) {

                boolean isBookmarked = toggleBookmark(bodyPartName);

                if (isBookmarked) {

                    Toast.makeText(BodyPartDetailActivity.this, bodyPartName + " Bookmarked!", Toast.LENGTH_SHORT).show();

                    bookmarkIcon.setText("📌"); // Pinned emoji

                } else {

                    Toast.makeText(BodyPartDetailActivity.this, bodyPartName + " Bookmark Removed!", Toast.LENGTH_SHORT).show();

                    bookmarkIcon.setText("🔖"); // Bookmark emoji

                }

            }

        });



// Initial state: check if bookmarked and set icon accordingly

        updateBookmarkIconState(bodyPartName);

    }



// Function to save note to internal storage

    private void saveNoteToStorage(String note, String bodyPartName) {

// Replace spaces to create a valid filename

        String filename = bodyPartName.replace(" ", "_") + "_note.txt";

        try (FileOutputStream fos = openFileOutput(filename, MODE_PRIVATE)) {

            fos.write(note.getBytes());

        } catch (Exception e) {

            e.printStackTrace();

            Toast.makeText(this, "Error saving note.", Toast.LENGTH_SHORT).show();

        }

    }



// Function to read note from internal storage

    private String readNoteFromStorage(String bodyPartName) {

        String note = "";

// Replace spaces to create a valid filename

        String filename = bodyPartName.replace(" ", "_") + "_note.txt";

        try {

            FileInputStream fis = openFileInput(filename);

            InputStreamReader isr = new InputStreamReader(fis);

            BufferedReader br = new BufferedReader(isr);

            StringBuilder sb = new StringBuilder();

            String line;

            while ((line = br.readLine()) != null) {

                sb.append(line).append("\n");

            }

            note = sb.toString().trim();

            br.close();

            isr.close();

            fis.close();

        } catch (Exception e) {

// File might not exist yet, that's okay. No need for toast here.

// e.printStackTrace(); // Uncomment for debugging if needed

        }

        return note;

    }



// --- Bookmark Logic using SharedPreferences ---

// NO DUPLICATE DECLARATION OF CONSTANTS HERE

    private boolean toggleBookmark(String bodyPartName) {

        android.content.SharedPreferences prefs = getSharedPreferences(BOOKMARKS_PREFS, MODE_PRIVATE);

// Create a mutable copy of the set, as the one from prefs is immutable

        Set<String> bookmarks = new HashSet<>(prefs.getStringSet(BOOKMARKS_KEY, new HashSet<>()));



        android.content.SharedPreferences.Editor editor = prefs.edit();

        boolean isBookmarked;



        if (bookmarks.contains(bodyPartName)) {

            bookmarks.remove(bodyPartName);

            isBookmarked = false;

        } else {

            bookmarks.add(bodyPartName);

            isBookmarked = true;

        }



        editor.putStringSet(BOOKMARKS_KEY, bookmarks);

        editor.apply(); // Use apply for async save (recommended), commit for sync save

        return isBookmarked;

    }



    private void updateBookmarkIconState(String bodyPartName) {

        android.content.SharedPreferences prefs = getSharedPreferences(BOOKMARKS_PREFS, MODE_PRIVATE);

        Set<String> bookmarks = prefs.getStringSet(BOOKMARKS_KEY, new HashSet<>());

        if (bookmarks.contains(bodyPartName)) {

            bookmarkIcon.setText("📌");

        } else {

            bookmarkIcon.setText("🔖");

        }

    }

}

